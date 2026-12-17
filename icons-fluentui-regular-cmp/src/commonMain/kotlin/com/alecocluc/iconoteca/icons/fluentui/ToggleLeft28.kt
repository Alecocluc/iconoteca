package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ToggleLeft28: ImageVector
    get() {
        if (_ToggleLeft28 != null) {
            return _ToggleLeft28!!
        }
        _ToggleLeft28 = ImageVector.Builder(
            name = "ToggleLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 17f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveTo(8f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(8f)
                close()
                moveToRelative(-4.5f, 6f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8f, 9.5f)
                horizontalLineToRelative(12f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                horizontalLineTo(8f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3.5f, 14f)
                close()
            }
        }.build()
        return _ToggleLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleLeft28: ImageVector? = null
