package subdomain.reverse.domain.calculatorapp

import android.os.Parcel
import kotlin.math.*
import android.os.Parcelable
import java.io.Serializable

enum class Operator {
    ADD, SUBTRACT, MULTIPLY, DIVIDE, SQUARE, SQUAREROOT, NROOT, NEXP, LN, LOG
}

fun getOperatorByOrdinal(ordinal: Int): Operator? {
    // Check if the ordinal is within the valid range
    return if (ordinal >= 0 && ordinal < Operator.entries.size) {
        Operator.entries[ordinal] // Access the enum entry by its index
    } else {
        null // Return null or throw an exception for invalid ordinals
    }
}


class Expression : Parcelable {

    val firstVal: Float
    val secondVal: Float
    val op: Operator

    constructor(`in`: Parcel) {
        this.firstVal = `in`.readFloat()
        this.secondVal = `in`.readFloat()
        this.op = getOperatorByOrdinal(`in`.readInt())!!
    }

    constructor(firstVal: Float, secondVal: Float, op: Operator) {
        this.firstVal = firstVal
        this.secondVal = secondVal
        this.op = op
    }

    fun toExpressionString() : String {

        val expString = when (op) {
            Operator.ADD -> firstVal.toString() + " + " + secondVal.toString()
            Operator.SUBTRACT -> firstVal.toString() + " - " + secondVal.toString()
            Operator.MULTIPLY -> firstVal.toString() + " * " + secondVal.toString()
            Operator.DIVIDE -> firstVal.toString() + " / " + secondVal.toString()
            Operator.SQUARE -> firstVal.toString() + "^2"
            Operator.SQUAREROOT -> "√" + firstVal.toString()
            Operator.NROOT -> secondVal.toString() + "√" + firstVal.toString()
            Operator.NEXP -> firstVal.toString() + " ^ " + secondVal.toString()
            Operator.LN -> "ln " + firstVal.toString()
            Operator.LOG -> "log " + firstVal.toString()
        }

        return expString
    }

    fun toExpressionValue(): Float {
        val expressionValue = when (op) {
            Operator.ADD -> firstVal + secondVal
            Operator.SUBTRACT -> firstVal - secondVal
            Operator.MULTIPLY -> firstVal * secondVal
            Operator.DIVIDE -> firstVal / secondVal
            Operator.SQUARE -> firstVal * firstVal
            Operator.SQUAREROOT -> sqrt(firstVal)
            Operator.NROOT -> firstVal.pow( 1f / secondVal)
            Operator.NEXP -> firstVal.pow( secondVal)
            Operator.LN -> ln(firstVal)
            Operator.LOG -> log(firstVal, 10f)
        }

        return expressionValue
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun writeToParcel(p0: Parcel, p1: Int) {
        p0.writeFloat(this.firstVal)
        p0.writeFloat(this.secondVal)
        p0.writeInt(this.op.ordinal)
    }

    companion object CREATOR: Parcelable.Creator<Expression?> {
        override fun createFromParcel(`in`: Parcel): Expression? {
            return Expression(`in`)
        }

        override fun newArray(size: Int): Array<Expression?> {
            return arrayOfNulls(size)
        }
    }
}

