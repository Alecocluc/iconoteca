package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoorTag20: ImageVector
    get() {
        if (_DoorTag20 != null) {
            return _DoorTag20!!
        }
        _DoorTag20 = ImageVector.Builder(
            name = "DoorTag20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.3f, 6.3f)
                arcTo(1f, 1f, 0f, true, true, 10f, 8f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7.05f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, -8.54f, -3.59f)
                arcTo(2f, 2f, 0f, true, false, 9.3f, 6.3f)
                close()
                moveTo(11.4f, 8.4f)
                arcTo(2f, 2f, 0f, true, false, 8.6f, 5.6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                arcTo(4f, 4f, 0f, false, true, 14f, 7f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, false, 1.41f, -0.59f)
                close()
                moveTo(8f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _DoorTag20!!
    }

@Suppress("ObjectPropertyName")
private var _DoorTag20: ImageVector? = null
