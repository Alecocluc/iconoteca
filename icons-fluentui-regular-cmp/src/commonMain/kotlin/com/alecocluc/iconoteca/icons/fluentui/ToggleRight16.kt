package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ToggleRight16: ImageVector
    get() {
        if (_ToggleRight16 != null) {
            return _ToggleRight16!!
        }
        _ToggleRight16 = ImageVector.Builder(
            name = "ToggleRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 10f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveTo(1f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(5f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                close()
                moveToRelative(4f, -3f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _ToggleRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleRight16: ImageVector? = null
