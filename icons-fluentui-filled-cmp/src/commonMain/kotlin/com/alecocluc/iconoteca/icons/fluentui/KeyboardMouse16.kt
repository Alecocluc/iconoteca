package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyboardMouse16: ImageVector
    get() {
        if (_KeyboardMouse16 != null) {
            return _KeyboardMouse16!!
        }
        _KeyboardMouse16 = ImageVector.Builder(
            name = "KeyboardMouse16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 15f, 2.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                verticalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 11.5f, 1f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-0.65f, 2.85f)
                curveToRelative(0.1f, -0.09f, 0.15f, -0.22f, 0.15f, -0.35f)
                verticalLineTo(2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.13f, 0.05f, 0.26f, 0.15f, 0.35f)
                curveToRelative(0.09f, 0.1f, 0.22f, 0.15f, 0.35f, 0.15f)
                curveToRelative(0.13f, 0f, 0.26f, -0.05f, 0.35f, -0.15f)
                close()
                moveTo(12.5f, 9f)
                curveToRelative(0.94f, 0f, 1.81f, -0.36f, 2.47f, -1.03f)
                lineToRelative(0.02f, -0.01f)
                lineToRelative(0.01f, -0.02f)
                verticalLineToRelative(3.31f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineToRelative(-6.5f)
                curveTo(1f, 3.78f, 1.78f, 3f, 2.75f, 3f)
                horizontalLineTo(9f)
                verticalLineToRelative(2.5f)
                arcTo(3.48f, 3.48f, 0f, false, false, 12.5f, 9f)
                close()
                moveTo(9f, 8.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveToRelative(-1f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveTo(3.25f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(3.5f, 11f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _KeyboardMouse16!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardMouse16: ImageVector? = null
