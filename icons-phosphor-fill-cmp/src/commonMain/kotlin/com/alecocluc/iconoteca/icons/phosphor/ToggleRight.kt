package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ToggleRight: ImageVector
    get() {
        if (_ToggleRight != null) {
            return _ToggleRight!!
        }
        _ToggleRight = ImageVector.Builder(
            name = "ToggleRight",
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
                moveToRelative(0f, 112f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 176f, 168f)
                close()
            }
        }.build()
        return _ToggleRight!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleRight: ImageVector? = null
