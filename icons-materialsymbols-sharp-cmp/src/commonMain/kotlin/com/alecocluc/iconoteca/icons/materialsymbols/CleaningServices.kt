package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CleaningServices: ImageVector
    get() {
        if (_CleaningServices != null) {
            return _CleaningServices!!
        }
        _CleaningServices = ImageVector.Builder(
            name = "CleaningServices",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 920f)
                lineTo(120f, 440f)
                lineTo(370f, 440f)
                lineTo(370f, 40f)
                lineTo(590f, 40f)
                lineTo(590f, 440f)
                lineTo(840f, 440f)
                lineTo(840f, 920f)
                lineTo(120f, 920f)
                close()
                moveTo(180f, 860f)
                lineTo(285f, 860f)
                lineTo(285f, 700f)
                lineTo(345f, 700f)
                lineTo(345f, 860f)
                lineTo(450f, 860f)
                lineTo(450f, 700f)
                lineTo(510f, 700f)
                lineTo(510f, 860f)
                lineTo(615f, 860f)
                lineTo(615f, 700f)
                lineTo(675f, 700f)
                lineTo(675f, 860f)
                lineTo(780f, 860f)
                lineTo(780f, 500f)
                lineTo(180f, 500f)
                lineTo(180f, 860f)
                close()
                moveTo(530f, 440f)
                lineTo(530f, 100f)
                lineTo(430f, 100f)
                lineTo(430f, 440f)
                lineTo(530f, 440f)
                close()
                moveTo(530f, 440f)
                lineTo(430f, 440f)
                lineTo(530f, 440f)
                close()
            }
        }.build()
        return _CleaningServices!!
    }

@Suppress("ObjectPropertyName")
private var _CleaningServices: ImageVector? = null
