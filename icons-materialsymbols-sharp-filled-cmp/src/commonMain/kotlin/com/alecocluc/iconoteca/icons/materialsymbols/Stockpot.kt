package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Stockpot: ImageVector
    get() {
        if (_Stockpot != null) {
            return _Stockpot!!
        }
        _Stockpot = ImageVector.Builder(
            name = "Stockpot",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 301f)
                lineTo(840f, 301f)
                lineTo(840f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(120f, 261f)
                lineTo(120f, 200f)
                lineTo(370f, 200f)
                lineTo(370f, 120f)
                lineTo(590f, 120f)
                lineTo(590f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 261f)
                lineTo(120f, 261f)
                close()
            }
        }.build()
        return _Stockpot!!
    }

@Suppress("ObjectPropertyName")
private var _Stockpot: ImageVector? = null
