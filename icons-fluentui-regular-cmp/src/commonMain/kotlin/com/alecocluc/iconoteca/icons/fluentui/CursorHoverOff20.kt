package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorHoverOff20: ImageVector
    get() {
        if (_CursorHoverOff20 != null) {
            return _CursorHoverOff20!!
        }
        _CursorHoverOff20 = ImageVector.Builder(
            name = "CursorHoverOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.39f, 4.1f)
                arcTo(2f, 2f, 0f, false, false, 2f, 6f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.3f)
                lineToRelative(5.7f, 5.7f)
                verticalLineToRelative(6.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.91f, 0.29f)
                lineToRelative(1.57f, -2.25f)
                lineToRelative(2.78f, 0.43f)
                lineToRelative(1.89f, 1.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(11.22f, 12.62f)
                lineToRelative(-1.74f, -0.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, 0.2f)
                lineToRelative(-0.84f, 1.2f)
                verticalLineToRelative(-4.2f)
                lineToRelative(3.07f, 3.06f)
                close()
                moveToRelative(2.84f, 0.01f)
                arcTo(2f, 2f, 0f, false, false, 18f, 13f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6.12f)
                lineToRelative(1f, 1f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.89f, 1f)
                lineToRelative(0.8f, 0.78f)
                close()
            }
        }.build()
        return _CursorHoverOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHoverOff20: ImageVector? = null
