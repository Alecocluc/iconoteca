package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ToggleLeft: ImageVector
    get() {
        if (_ToggleLeft != null) {
            return _ToggleLeft!!
        }
        _ToggleLeft = ImageVector.Builder(
            name = "ToggleLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 56f)
                horizontalLineTo(80f)
                arcToRelative(72f, 72f, 0f, false, false, 0f, 144f)
                horizontalLineToRelative(96f)
                arcToRelative(72f, 72f, 0f, false, false, 0f, -144f)
                close()
                moveTo(80f, 168f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 80f, 168f)
                close()
            }
        }.build()
        return _ToggleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleLeft: ImageVector? = null
