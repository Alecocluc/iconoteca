package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoorTag24: ImageVector
    get() {
        if (_DoorTag24 != null) {
            return _DoorTag24!!
        }
        _DoorTag24 = ImageVector.Builder(
            name = "DoorTag24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 17.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(10.8f, 7.1f)
                arcTo(1.5f, 1.5f, 0f, true, true, 12f, 9.5f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcTo(6f, 6f, 0f, false, false, 7.2f, 4.4f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 3.6f, 2.7f)
                close()
                moveTo(12f, 5f)
                arcToRelative(3f, 3f, 0f, false, false, -2.4f, 1.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.2f, -0.9f)
                arcTo(4.5f, 4.5f, 0f, false, true, 16.5f, 8f)
                verticalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                close()
            }
        }.build()
        return _DoorTag24!!
    }

@Suppress("ObjectPropertyName")
private var _DoorTag24: ImageVector? = null
