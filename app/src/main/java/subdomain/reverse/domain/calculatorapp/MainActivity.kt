package subdomain.reverse.domain.calculatorapp

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var firstNumValue: Float? = null
    var op: Operator? = null
    var secondNumValue: Float? = null
    var isShowingResult = false

    var history: MutableList<Expression> = mutableListOf<Expression>()

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val oneButton = findViewById<Button>(R.id.numOne).setOnClickListener {
            addCharToCurrentNum("1")
        }

        val twoButton = findViewById<Button>(R.id.numTwo).setOnClickListener {
            addCharToCurrentNum("2")
        }

        val threeButton = findViewById<Button>(R.id.numThree).setOnClickListener {
            addCharToCurrentNum("3")
        }

        val fourButton = findViewById<Button>(R.id.numFour).setOnClickListener {
            addCharToCurrentNum("4")
        }

        val fiveButton = findViewById<Button>(R.id.numFive).setOnClickListener {
            addCharToCurrentNum("5")
        }

        val sixButton = findViewById<Button>(R.id.numSix).setOnClickListener {
            addCharToCurrentNum("6")
        }

        val sevenButton = findViewById<Button>(R.id.numSeven).setOnClickListener {
            addCharToCurrentNum("7")
        }

        val eightButton = findViewById<Button>(R.id.numEight).setOnClickListener {
            addCharToCurrentNum("8")
        }

        val nineButton = findViewById<Button>(R.id.numNine).setOnClickListener {
            addCharToCurrentNum("9")
        }

        val zeroButton = findViewById<Button>(R.id.numZero).setOnClickListener {
            addCharToCurrentNum("0")
        }

        val dotButton = findViewById<Button>(R.id.buttonDot).setOnClickListener {
            addCharToCurrentNum(".")
        }

        val clearButton = findViewById<Button>(R.id.buttonClear).setOnClickListener {
            val textViewNum = findViewById<TextView>(R.id.textViewNum)
            textViewNum.text = ""
        }

        val plusButton = findViewById<Button>(R.id.buttonPlus).setOnClickListener {
            if (saveCurrentNumToFirstNumValue()) {
                op = Operator.ADD
            }
        }

        val minusButton = findViewById<Button>(R.id.buttonMinus).setOnClickListener {
            if (saveCurrentNumToFirstNumValue()) {
                op = Operator.SUBTRACT
            }
        }

        val multiplyButton = findViewById<Button>(R.id.buttonMultiply).setOnClickListener {
            if (saveCurrentNumToFirstNumValue()) {
                op = Operator.MULTIPLY
            }
        }

        val divideButton = findViewById<Button>(R.id.buttonDivide).setOnClickListener {
            if (saveCurrentNumToFirstNumValue()) {
                op = Operator.DIVIDE
            }
        }

        val positiveNegativeButton = findViewById<Button>(R.id.buttonPositiveNegative).setOnClickListener {
            flipPositiveNegative()
        }

        val equalButton = findViewById<Button>(R.id.buttonEqual).setOnClickListener {
            if (firstNumValue != null && op != null && saveCurrentNumToSecondNumValue())
            {
                val exp = Expression(firstNumValue!!, secondNumValue!!, op!!)
                ExpressionStore.history.add(exp)
                calculateExpression(exp)
            }
        }

        val squareButton = findViewById<Button>(R.id.squareButton)

        if (squareButton != null) {
            squareButton.setOnClickListener {
                if (saveCurrentNumToFirstNumValue()) {
                    op = Operator.SQUARE
                }

                val exp = Expression(firstNumValue!!, 0f, op!!)
                calculateExpression(exp)
            }
        }

        val squareRootButton = findViewById<Button>(R.id.rootButton)

        if (squareRootButton != null) {
            squareRootButton.setOnClickListener {
                if (saveCurrentNumToFirstNumValue()) {
                    op = Operator.SQUAREROOT
                }

                val exp = Expression(firstNumValue!!, 0f, op!!)
                calculateExpression(exp)
            }
        }

        val nrootButton = findViewById<Button>(R.id.nrootButton)

        if (nrootButton != null) {
            nrootButton.setOnClickListener {
                if (saveCurrentNumToFirstNumValue()) {
                    op = Operator.NROOT
                }
            }
        }

        val nExpButton = findViewById<Button>(R.id.nExpButton)

        if (nExpButton != null) {
            nExpButton.setOnClickListener {
                if (saveCurrentNumToFirstNumValue()) {
                    op = Operator.NEXP
                }
            }
        }

        val logButton = findViewById<Button>(R.id.logButton)

        if (logButton != null) {
            logButton.setOnClickListener {
                if (saveCurrentNumToFirstNumValue()) {
                    op = Operator.LOG
                }

                val exp = Expression(firstNumValue!!, 0f, op!!)
                ExpressionStore.history.add(exp)
                calculateExpression(exp)
            }
        }

        val lnButton = findViewById<Button>(R.id.lnButton)

        if (lnButton != null) {
            lnButton.setOnClickListener {
                if (saveCurrentNumToFirstNumValue()) {
                    op = Operator.LN
                }

                val exp = Expression(firstNumValue!!, 0f, op!!)
                ExpressionStore.history.add(exp)
                calculateExpression(exp)
            }
        }

        val historyButton = findViewById<Button>(R.id.buttonHistory).setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }

        val exp = intent.getParcelableExtra("historyClicked", Expression::class.java)
        if (exp != null) {
            calculateExpression(exp)
        }
    }

    fun calculateExpression(exp: Expression) {
        firstNumValue = null
        op = null
        secondNumValue = null
        findViewById<TextView>(R.id.textViewNum).text = exp.toExpressionValue().toString()
        isShowingResult = true
    }

    fun saveCurrentNumToFirstNumValue(): Boolean {
        val textViewNum = findViewById<TextView>(R.id.textViewNum)
        val currentVal = textViewNum.text.toString().toFloatOrNull()
        if (currentVal != null)
        {
            firstNumValue = currentVal
            textViewNum.text = ""
            return true
        }
        return false
    }

    fun saveCurrentNumToSecondNumValue(): Boolean {
        val textViewNum = findViewById<TextView>(R.id.textViewNum)
        val currentVal = textViewNum.text.toString().toFloatOrNull()
        if (currentVal != null)
        {
            secondNumValue = currentVal
            textViewNum.text = ""
            return true
        }
        return false
    }

    fun addCharToCurrentNum(c: String) {
        val textViewNum = findViewById<TextView>(R.id.textViewNum)
        if (isShowingResult && op == null) {
            textViewNum.text = ""
            firstNumValue = null
            isShowingResult = false
        }

        val currentVal = textViewNum.text.toString()
        val newVal = currentVal + c
        if (newVal.toFloatOrNull() != null) {
            textViewNum.text = newVal
        }
    }

    fun flipPositiveNegative() {
        val textViewNum = findViewById<TextView>(R.id.textViewNum)
        if (isShowingResult && op == null) {
            textViewNum.text = ""
            firstNumValue = null
            isShowingResult = false
        }

        val currentVal = textViewNum.text.toString()

        if (currentVal.length > 0)
        {
            if (currentVal.elementAt(0) == '-') {
                textViewNum.text = currentVal.substring(1, currentVal.length)
            } else {
                textViewNum.text = "-" + currentVal
            }
        }

    }
}