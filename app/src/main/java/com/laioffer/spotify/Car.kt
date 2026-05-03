package com.laioffer.spotify

import javax.inject.Inject
import javax.inject.Singleton

class Car @Inject constructor(val engine: Engine){
    constructor(): this(Engine())
}
@Singleton
class Engine @Inject constructor(){

}