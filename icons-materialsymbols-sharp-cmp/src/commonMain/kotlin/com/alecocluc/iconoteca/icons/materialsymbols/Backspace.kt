package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Backspace: ImageVector
    get() {
        if (_Backspace != null) {
            return _Backspace!!
        }
        _Backspace = ImageVector.Builder(
            name = "Backspace",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 634f)
                lineTo(560f, 522f)
                lineTo(672f, 634f)
                lineTo(715f, 591f)
                lineTo(602f, 480f)
                lineTo(713f, 369f)
                lineTo(670f, 326f)
                lineTo(560f, 438f)
                lineTo(448f, 326f)
                lineTo(405f, 369f)
                lineTo(518f, 480f)
                lineTo(405f, 591f)
                lineTo(448f, 634f)
                close()
                moveTo(320f, 800f)
                lineTo(80f, 480f)
                lineTo(319f, 160f)
                lineTo(881f, 160f)
                lineTo(881f, 800f)
                lineTo(320f, 800f)
                close()
                moveTo(155f, 480f)
                lineTo(350f, 740f)
                lineTo(821f, 740f)
                lineTo(821f, 220f)
                lineTo(350f, 220f)
                lineTo(155f, 480f)
                close()
                moveTo(488f, 480f)
                close()
            }
        }.build()
        return _Backspace!!
    }

@Suppress("ObjectPropertyName")
private var _Backspace: ImageVector? = null
