package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardDoubleArrowLeft: ImageVector
    get() {
        if (_KeyboardDoubleArrowLeft != null) {
            return _KeyboardDoubleArrowLeft!!
        }
        _KeyboardDoubleArrowLeft = ImageVector.Builder(
            name = "KeyboardDoubleArrowLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(453f, 719f)
                lineTo(213f, 479f)
                lineTo(453f, 239f)
                lineTo(495f, 281f)
                lineTo(297f, 479f)
                lineTo(495f, 677f)
                lineTo(453f, 719f)
                close()
                moveTo(706f, 719f)
                lineTo(466f, 479f)
                lineTo(706f, 239f)
                lineTo(748f, 281f)
                lineTo(550f, 479f)
                lineTo(748f, 677f)
                lineTo(706f, 719f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowLeft: ImageVector? = null
