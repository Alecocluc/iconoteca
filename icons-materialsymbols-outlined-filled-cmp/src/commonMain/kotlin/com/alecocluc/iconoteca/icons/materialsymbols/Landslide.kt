package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Landslide: ImageVector
    get() {
        if (_Landslide != null) {
            return _Landslide!!
        }
        _Landslide = ImageVector.Builder(
            name = "Landslide",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 700f)
                lineTo(240f, 751f)
                lineTo(675f, 607f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(240f, 689f)
                lineTo(80f, 635f)
                lineTo(80f, 540f)
                lineTo(240f, 591f)
                lineTo(504f, 506f)
                lineTo(633f, 557f)
                lineTo(240f, 689f)
                close()
                moveTo(740f, 560f)
                lineTo(920f, 480f)
                lineTo(920f, 320f)
                lineTo(740f, 280f)
                lineTo(640f, 360f)
                lineTo(640f, 480f)
                lineTo(740f, 560f)
                close()
                moveTo(240f, 529f)
                lineTo(80f, 475f)
                lineTo(80f, 320f)
                lineTo(320f, 320f)
                lineTo(429f, 466f)
                lineTo(240f, 529f)
                close()
                moveTo(480f, 320f)
                lineTo(680f, 240f)
                lineTo(680f, 40f)
                lineTo(480f, 0f)
                lineTo(360f, 80f)
                lineTo(360f, 240f)
                lineTo(480f, 320f)
                close()
            }
        }.build()
        return _Landslide!!
    }

@Suppress("ObjectPropertyName")
private var _Landslide: ImageVector? = null
