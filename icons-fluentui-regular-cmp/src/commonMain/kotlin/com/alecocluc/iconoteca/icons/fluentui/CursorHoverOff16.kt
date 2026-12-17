package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorHoverOff16: ImageVector
    get() {
        if (_CursorHoverOff16 != null) {
            return _CursorHoverOff16!!
        }
        _CursorHoverOff16 = ImageVector.Builder(
            name = "CursorHoverOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.3f, 13f)
                lineToRelative(1.85f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2f, -2f)
                lineToRelative(-11f, -11f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.39f, 3.1f)
                arcTo(2f, 2f, 0f, false, false, 1f, 5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.3f)
                lineTo(8f, 8.7f)
                verticalLineToRelative(5.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.3f)
                lineToRelative(1.35f, -1.8f)
                horizontalLineToRelative(2.04f)
                close()
                moveToRelative(-1f, -1f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.2f)
                lineTo(9f, 13f)
                verticalLineTo(9.7f)
                lineToRelative(2.3f, 2.3f)
                close()
                moveToRelative(1.81f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, 0.89f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6.12f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -1.1f, 1.78f)
                lineToRelative(-0.79f, -0.79f)
                close()
            }
        }.build()
        return _CursorHoverOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHoverOff16: ImageVector? = null
