package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyboardShiftUppercase24: ImageVector
    get() {
        if (_KeyboardShiftUppercase24 != null) {
            return _KeyboardShiftUppercase24!!
        }
        _KeyboardShiftUppercase24 = ImageVector.Builder(
            name = "KeyboardShiftUppercase24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.32f, 2.6f)
                curveToRelative(-0.7f, -0.8f, -1.94f, -0.8f, -2.64f, 0f)
                lineToRelative(-8.25f, 9.5f)
                arcTo(1.75f, 1.75f, 0f, false, false, 3.75f, 15f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(3.24f)
                curveToRelative(1.5f, 0f, 2.31f, -1.76f, 1.33f, -2.9f)
                lineToRelative(-8.25f, -9.5f)
                close()
                moveToRelative(-1.51f, 0.99f)
                curveToRelative(0.1f, -0.12f, 0.28f, -0.12f, 0.38f, 0f)
                lineToRelative(8.24f, 9.5f)
                curveToRelative(0.14f, 0.16f, 0.03f, 0.41f, -0.19f, 0.41f)
                horizontalLineToRelative(-3.99f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.18f, -0.41f)
                lineToRelative(8.24f, -9.5f)
                close()
                moveTo(7.75f, 20.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _KeyboardShiftUppercase24!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardShiftUppercase24: ImageVector? = null
