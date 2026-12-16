package com.skydoves.pokedex

import com.skydoves.pokedex.core.model.Pokemon
import org.junit.Assert.assertEquals
import org.junit.Test

class PokemonImageUrlTest {

  @Test
  fun imageUrlHandlesMissingTrailingSlashAndMalformedInput() {
    val prefix =
      "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/"
    val cases = listOf(
      "https://pokeapi.co/api/v2/pokemon/25/" to prefix + "25.png",
      "https://pokeapi.co/api/v2/pokemon/25" to prefix + "25.png",
      "" to "",
      "incorrecto" to "",
      "https://pokeapi.co/api/v2/pokemon/" to "",
      "https://pokeapi.co/api/v2/pokemon/abc/" to ""
    )
    cases.forEach { (url, expected) ->
      assertEquals(expected, Pokemon(name = "demo", url = url).getImageUrl())
    }
  }
}
