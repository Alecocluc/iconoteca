package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CursorHoverOff16: ImageVector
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
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.39f, 3.1f)
                arcTo(2f, 2f, 0f, false, false, 1f, 5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.23f, 0.05f, -0.45f, 0.15f, -0.65f)
                lineToRelative(0.85f, 0.86f)
                verticalLineToRelative(5.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.3f)
                lineToRelative(1.35f, -1.8f)
                horizontalLineToRelative(2.04f)
                close()
                moveToRelative(1.6f, -1.22f)
                arcTo(2f, 2f, 0f, false, false, 15f, 10f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5.12f)
                lineToRelative(8.79f, 8.78f)
                close()
            }
        }.build()
        return _CursorHoverOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHoverOff16: ImageVector? = null
