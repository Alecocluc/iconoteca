package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.StatMinus2: ImageVector
    get() {
        if (_StatMinus2 != null) {
            return _StatMinus2!!
        }
        _StatMinus2 = ImageVector.Builder(
            name = "StatMinus2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 676f)
                lineTo(657f, 499f)
                quadTo(666f, 490f, 678f, 490f)
                quadTo(690f, 490f, 699f, 499f)
                quadTo(708f, 508f, 708f, 520f)
                quadTo(708f, 532f, 699f, 541f)
                lineTo(522f, 718f)
                quadTo(505f, 735f, 480f, 735f)
                quadTo(455f, 735f, 438f, 718f)
                lineTo(261f, 541f)
                quadTo(252f, 532f, 252f, 520f)
                quadTo(252f, 508f, 261f, 499f)
                quadTo(270f, 490f, 282f, 490f)
                quadTo(294f, 490f, 303f, 499f)
                lineTo(480f, 676f)
                close()
                moveTo(480f, 423f)
                lineTo(657f, 246f)
                quadTo(666f, 237f, 678f, 237f)
                quadTo(690f, 237f, 699f, 246f)
                quadTo(708f, 255f, 708f, 267f)
                quadTo(708f, 279f, 699f, 288f)
                lineTo(522f, 465f)
                quadTo(505f, 482f, 480f, 482f)
                quadTo(455f, 482f, 438f, 465f)
                lineTo(261f, 288f)
                quadTo(252f, 279f, 252f, 267f)
                quadTo(252f, 255f, 261f, 246f)
                quadTo(270f, 237f, 282f, 237f)
                quadTo(294f, 237f, 303f, 246f)
                lineTo(480f, 423f)
                close()
            }
        }.build()
        return _StatMinus2!!
    }

@Suppress("ObjectPropertyName")
private var _StatMinus2: ImageVector? = null
