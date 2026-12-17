package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Lda: ImageVector
    get() {
        if (_Lda != null) {
            return _Lda!!
        }
        _Lda = ImageVector.Builder(
            name = "Lda",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 880f)
                lineTo(450f, 747f)
                lineTo(200f, 642f)
                lineTo(200f, 440f)
                lineTo(450f, 440f)
                lineTo(450f, 320f)
                lineTo(380f, 320f)
                quadTo(355.25f, 320f, 337.63f, 302.37f)
                quadTo(320f, 284.75f, 320f, 260f)
                lineTo(320f, 140f)
                quadTo(320f, 115.25f, 337.63f, 97.62f)
                quadTo(355.25f, 80f, 380f, 80f)
                lineTo(580f, 80f)
                quadTo(604.75f, 80f, 622.38f, 97.62f)
                quadTo(640f, 115.25f, 640f, 140f)
                lineTo(640f, 260f)
                quadTo(640f, 284.75f, 622.38f, 302.37f)
                quadTo(604.75f, 320f, 580f, 320f)
                lineTo(510f, 320f)
                lineTo(510f, 440f)
                lineTo(760f, 440f)
                lineTo(760f, 642f)
                lineTo(510f, 747f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
                moveTo(380f, 260f)
                lineTo(580f, 260f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 260f)
                close()
                moveTo(450f, 682f)
                lineTo(450f, 500f)
                lineTo(260f, 500f)
                lineTo(260f, 602f)
                lineTo(450f, 682f)
                close()
                moveTo(510f, 682f)
                lineTo(700f, 602f)
                lineTo(700f, 500f)
                lineTo(510f, 500f)
                lineTo(510f, 682f)
                close()
                moveTo(380f, 260f)
                lineTo(380f, 140f)
                lineTo(380f, 260f)
                close()
            }
        }.build()
        return _Lda!!
    }

@Suppress("ObjectPropertyName")
private var _Lda: ImageVector? = null
