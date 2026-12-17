package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ToggleRight28: ImageVector
    get() {
        if (_ToggleRight28 != null) {
            return _ToggleRight28!!
        }
        _ToggleRight28 = ImageVector.Builder(
            name = "ToggleRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 17f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
                moveToRelative(1f, -9f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(8f)
                arcTo(6f, 6f, 0f, false, true, 8f, 8f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(4.5f, 6f)
                arcTo(4.5f, 4.5f, 0f, false, false, 20f, 9.5f)
                horizontalLineTo(8f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                horizontalLineToRelative(12f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                close()
            }
        }.build()
        return _ToggleRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleRight28: ImageVector? = null
