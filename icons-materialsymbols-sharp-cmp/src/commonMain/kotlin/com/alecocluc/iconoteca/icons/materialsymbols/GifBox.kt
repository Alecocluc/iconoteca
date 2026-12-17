package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.GifBox: ImageVector
    get() {
        if (_GifBox != null) {
            return _GifBox!!
        }
        _GifBox = ImageVector.Builder(
            name = "GifBox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(452f, 600f)
                lineTo(500f, 600f)
                lineTo(500f, 360f)
                lineTo(452f, 360f)
                lineTo(452f, 600f)
                close()
                moveTo(240f, 600f)
                lineTo(392f, 600f)
                lineTo(392f, 480f)
                lineTo(344f, 480f)
                lineTo(344f, 552f)
                lineTo(288f, 552f)
                lineTo(288f, 408f)
                lineTo(392f, 408f)
                lineTo(392f, 360f)
                lineTo(240f, 360f)
                lineTo(240f, 600f)
                close()
                moveTo(560f, 600f)
                lineTo(608f, 600f)
                lineTo(608f, 516f)
                lineTo(678f, 516f)
                lineTo(678f, 468f)
                lineTo(608f, 468f)
                lineTo(608f, 408f)
                lineTo(720f, 408f)
                lineTo(720f, 360f)
                lineTo(560f, 360f)
                lineTo(560f, 600f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _GifBox!!
    }

@Suppress("ObjectPropertyName")
private var _GifBox: ImageVector? = null
