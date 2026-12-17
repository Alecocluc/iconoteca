package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardTabRtl: ImageVector
    get() {
        if (_KeyboardTabRtl != null) {
            return _KeyboardTabRtl!!
        }
        _KeyboardTabRtl = ImageVector.Builder(
            name = "KeyboardTabRtl",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 720f)
                lineTo(80f, 720f)
                lineTo(80f, 240f)
                lineTo(140f, 240f)
                lineTo(140f, 720f)
                close()
                moveTo(480f, 721f)
                lineTo(239f, 480f)
                lineTo(480f, 239f)
                lineTo(522f, 281f)
                lineTo(354f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(354f, 510f)
                lineTo(523f, 679f)
                lineTo(480f, 721f)
                close()
            }
        }.build()
        return _KeyboardTabRtl!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardTabRtl: ImageVector? = null
