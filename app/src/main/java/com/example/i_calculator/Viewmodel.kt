package com.example.i_calculator

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import org.mozilla.javascript.Context
import org.mozilla.javascript.Scriptable

class simpleview: ViewModel() {

    private val _equation = MutableLiveData("")
    val equation: LiveData<String> = _equation

    private val _result = MutableLiveData("")
    val result: LiveData<String> = _result

    fun logic(btn: String) {
        Log.i("Clicked", btn)
        _equation.value?.let {
            if (btn == "AC") {
                _equation.value = ""
                _result.value = ""
                return
            }
            if (btn == "C") {
                _equation.value = it.dropLast(1)
                _result.value = it.dropLast(1)
                return
            }


        }
        if (btn == "=") {
            _result.value = equation.value
            return

        }
        _equation.value = equation.value + btn
        try {
            _result.value = resultfun(_equation.value!!).toString()

        }catch (_: Exception){}


    }

    fun resultfun(str: String): String
    {
      val context : Context = Context.enter()
        context.optimizationLevel = -1
       val scriptable = context.initStandardObjects()
        var final  = context.evaluateString(scriptable,str,"Javascript",1,null).toString()
        if(final.endsWith(".0")){
            final = final.replace(".0","")
        }
        return final


    }



}