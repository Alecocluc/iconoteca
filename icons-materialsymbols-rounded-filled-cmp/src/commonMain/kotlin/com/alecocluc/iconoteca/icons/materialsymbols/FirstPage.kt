package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FirstPage: ImageVector
    get() {
        if (_FirstPage != null) {
            return _FirstPage!!
        }
        _FirstPage = ImageVector.Builder(
            name = "FirstPage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248.5f, 711.5f)
                quadTo(240f, 703f, 240f, 690f)
                lineTo(240f, 270f)
                quadTo(240f, 257f, 248.5f, 248.5f)
                quadTo(257f, 240f, 270f, 240f)
                quadTo(283f, 240f, 291.5f, 248.5f)
                quadTo(300f, 257f, 300f, 270f)
                lineTo(300f, 690f)
                quadTo(300f, 703f, 291.5f, 711.5f)
                quadTo(283f, 720f, 270f, 720f)
                quadTo(257f, 720f, 248.5f, 711.5f)
                close()
                moveTo(539f, 483f)
                lineTo(709f, 653f)
                quadTo(718f, 662f, 717.5f, 674f)
                quadTo(717f, 686f, 708f, 695f)
                quadTo(699f, 704f, 686.5f, 704f)
                quadTo(674f, 704f, 665f, 695f)
                lineTo(474f, 504f)
                quadTo(469f, 499f, 467f, 494f)
                quadTo(465f, 489f, 465f, 483f)
                quadTo(465f, 477f, 467f, 472f)
                quadTo(469f, 467f, 474f, 462f)
                lineTo(666f, 270f)
                quadTo(675f, 261f, 687.5f, 261f)
                quadTo(700f, 261f, 709f, 270f)
                quadTo(718f, 279f, 718f, 291.5f)
                quadTo(718f, 304f, 709f, 313f)
                lineTo(539f, 483f)
                close()
            }
        }.build()
        return _FirstPage!!
    }

@Suppress("ObjectPropertyName")
private var _FirstPage: ImageVector? = null
