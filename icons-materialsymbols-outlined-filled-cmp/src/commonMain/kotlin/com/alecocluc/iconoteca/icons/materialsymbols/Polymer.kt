package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Polymer: ImageVector
    get() {
        if (_Polymer != null) {
            return _Polymer!!
        }
        _Polymer = ImageVector.Builder(
            name = "Polymer",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198f, 800f)
                lineTo(20f, 480f)
                lineTo(200f, 160f)
                lineTo(337f, 160f)
                lineTo(158f, 480f)
                lineTo(278f, 696f)
                lineTo(607f, 160f)
                lineTo(759f, 160f)
                lineTo(940f, 480f)
                lineTo(760f, 800f)
                lineTo(623f, 800f)
                lineTo(802f, 480f)
                lineTo(681f, 266f)
                lineTo(354f, 800f)
                lineTo(198f, 800f)
                close()
            }
        }.build()
        return _Polymer!!
    }

@Suppress("ObjectPropertyName")
private var _Polymer: ImageVector? = null
