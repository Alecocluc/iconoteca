package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardBackspace: ImageVector
    get() {
        if (_KeyboardBackspace != null) {
            return _KeyboardBackspace!!
        }
        _KeyboardBackspace = ImageVector.Builder(
            name = "KeyboardBackspace",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(359f, 718f)
                lineTo(120f, 479f)
                lineTo(359f, 240f)
                lineTo(402f, 283f)
                lineTo(236f, 449f)
                lineTo(840f, 449f)
                lineTo(840f, 509f)
                lineTo(236f, 509f)
                lineTo(402f, 675f)
                lineTo(359f, 718f)
                close()
            }
        }.build()
        return _KeyboardBackspace!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardBackspace: ImageVector? = null
