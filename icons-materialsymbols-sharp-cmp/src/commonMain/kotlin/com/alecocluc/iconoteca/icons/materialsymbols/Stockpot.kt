package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Stockpot: ImageVector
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
                moveTo(180f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 361f)
                lineTo(180f, 361f)
                lineTo(180f, 740f)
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
                moveTo(480f, 550f)
                close()
            }
        }.build()
        return _Stockpot!!
    }

@Suppress("ObjectPropertyName")
private var _Stockpot: ImageVector? = null
