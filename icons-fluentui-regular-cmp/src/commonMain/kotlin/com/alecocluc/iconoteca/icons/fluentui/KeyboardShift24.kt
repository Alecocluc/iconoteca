package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyboardShift24: ImageVector
    get() {
        if (_KeyboardShift24 != null) {
            return _KeyboardShift24!!
        }
        _KeyboardShift24 = ImageVector.Builder(
            name = "KeyboardShift24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.68f, 2.6f)
                curveToRelative(0.7f, -0.8f, 1.94f, -0.8f, 2.64f, 0f)
                lineToRelative(8.25f, 9.5f)
                curveToRelative(0.98f, 1.14f, 0.17f, 2.9f, -1.33f, 2.9f)
                horizontalLineTo(17f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-6.5f)
                curveTo(7.78f, 22f, 7f, 21.22f, 7f, 20.25f)
                verticalLineTo(15f)
                horizontalLineTo(3.75f)
                curveToRelative(-1.5f, 0f, -2.3f, -1.76f, -1.32f, -2.9f)
                lineToRelative(8.25f, -9.5f)
                close()
                moveToRelative(1.5f, 0.99f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.37f, 0f)
                lineToRelative(-8.24f, 9.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0.18f, 0.41f)
                horizontalLineToRelative(4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4f)
                curveToRelative(0.2f, 0f, 0.32f, -0.25f, 0.18f, -0.41f)
                lineToRelative(-8.24f, -9.5f)
                close()
            }
        }.build()
        return _KeyboardShift24!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardShift24: ImageVector? = null
