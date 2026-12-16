/*
 * Designed and developed by 2022 skydoves (Jaewoong Eum)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.skydoves.pokedex.ui.main

import androidx.annotation.MainThread
import androidx.databinding.Bindable
import androidx.lifecycle.viewModelScope
import com.skydoves.bindables.BindingViewModel
import com.skydoves.bindables.asBindingProperty
import com.skydoves.bindables.bindingProperty
import com.skydoves.core.data.repository.MainRepository
import com.skydoves.pokedex.core.model.Pokemon
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.onCompletion
import timber.log.Timber
import java.util.concurrent.atomic.AtomicBoolean
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
  private val mainRepository: MainRepository
) : BindingViewModel() {

  @get:Bindable
  var isLoading: Boolean by bindingProperty(true)
    private set

  @get:Bindable
  var loadFailed: Boolean by bindingProperty(false)
    private set

  private data class PageRequest(val page: Int, val attempt: Int = 0)

  private val pageRequest = MutableStateFlow(PageRequest(0))
  private val pokemonListFlow = pageRequest.flatMapLatest { request ->
    // El repositorio notifica errores desde E/S. La UI se actualiza al terminar el flujo.
    val failed = AtomicBoolean(false)
    mainRepository.fetchPokemonList(
      page = request.page,
      onStart = {},
      onComplete = {},
      onError = { failed.set(true) }
    ).catch { exception ->
      Timber.w(exception, "Could not load Pokémon page %s", request.page)
      failed.set(true)
    }.onCompletion { cause ->
      if (cause == null) {
        loadFailed = failed.get()
        isLoading = false
      }
    }
  }

  @get:Bindable
  val pokemonList: List<Pokemon> by pokemonListFlow.asBindingProperty(viewModelScope, emptyList())

  init {
    Timber.d("init MainViewModel")
  }

  @MainThread
  fun fetchNextPokemonList() {
    if (isLoading || loadFailed) return

    startRequest(PageRequest(pageRequest.value.page + 1))
  }

  @MainThread
  fun retryPokemonList() {
    if (isLoading || !loadFailed) return

    // Cambia el intento sin avanzar: una página fallida nunca se salta.
    val current = pageRequest.value
    startRequest(current.copy(attempt = current.attempt + 1))
  }

  private fun startRequest(request: PageRequest) {
    isLoading = true
    loadFailed = false
    pageRequest.value = request
  }
}
