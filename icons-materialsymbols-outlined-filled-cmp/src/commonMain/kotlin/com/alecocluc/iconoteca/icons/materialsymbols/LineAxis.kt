package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LineAxis: ImageVector
    get() {
        if (_LineAxis != null) {
            return _LineAxis!!
        }
        _LineAxis = ImageVector.Builder(
            name = "LineAxis",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 775f)
                lineTo(94f, 729f)
                lineTo(394f, 429f)
                lineTo(554f, 590f)
                lineTo(647f, 486f)
                lineTo(398f, 248f)
                lineTo(140f, 506f)
                lineTo(94f, 460f)
                lineTo(394f, 160f)
                lineTo(687f, 440f)
                lineTo(852f, 255f)
                lineTo(894f, 296f)
                lineTo(730f, 481f)
                lineTo(893f, 637f)
                lineTo(850f, 680f)
                lineTo(690f, 527f)
                lineTo(554f, 680f)
                lineTo(394f, 521f)
                lineTo(140f, 775f)
                close()
            }
        }.build()
        return _LineAxis!!
    }

@Suppress("ObjectPropertyName")
private var _LineAxis: ImageVector? = null
