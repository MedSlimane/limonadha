package com.example.limonadha

class Lemon(var state: Int= 1, var squezzeCount: Int = 0) {

    fun initLemon() {
        state = 1;
        squezzeCount = (1..6).random()
    }

    fun squeezeLemon() {
        when(state) {
            // lemon tree
            1 -> state = 2
            // squeeze the lemon
            2 -> {
                if (squezzeCount > 0) {
                    squezzeCount--
                } else {
                    state = 3
                }
            }
            // drink the lemon
            3 -> state = 4
            // restart the game
            4 -> state = 1
        }
    }
}