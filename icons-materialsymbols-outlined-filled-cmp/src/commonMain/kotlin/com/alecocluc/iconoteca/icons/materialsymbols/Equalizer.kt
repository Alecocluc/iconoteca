package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Equalizer: ImageVector
    get() {
        if (_Equalizer != null) {
            return _Equalizer!!
        }
        _Equalizer = ImageVector.Builder(
            name = "Equalizer",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 800f)
                lineTo(160f, 480f)
                lineTo(300f, 480f)
                lineTo(300f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(410f, 800f)
                lineTo(410f, 160f)
                lineTo(550f, 160f)
                lineTo(550f, 800f)
                lineTo(410f, 800f)
                close()
                moveTo(660f, 800f)
                lineTo(660f, 360f)
                lineTo(800f, 360f)
                lineTo(800f, 800f)
                lineTo(660f, 800f)
                close()
            }
        }.build()
        return _Equalizer!!
    }

@Suppress("ObjectPropertyName")
private var _Equalizer: ImageVector? = null
