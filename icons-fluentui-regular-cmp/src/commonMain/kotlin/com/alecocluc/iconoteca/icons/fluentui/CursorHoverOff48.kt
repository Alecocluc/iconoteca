package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorHoverOff48: ImageVector
    get() {
        if (_CursorHoverOff48 != null) {
            return _CursorHoverOff48!!
        }
        _CursorHoverOff48 = ImageVector.Builder(
            name = "CursorHoverOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(36.1f, 37.88f)
                lineToRelative(5.77f, 5.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineToRelative(-6f, -6f)
                lineToRelative(-15.5f, -15.5f)
                lineToRelative(-16f, -16f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineTo(6.7f, 8.47f)
                curveToRelative(-1.6f, 0.76f, -2.7f, 2.4f, -2.7f, 4.28f)
                verticalLineToRelative(18.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 8.75f, 36f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(8.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-18.5f)
                curveToRelative(0f, -1.24f, 1f, -2.24f, 2.23f, -2.25f)
                lineTo(20f, 21.77f)
                verticalLineToRelative(20.98f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.29f, 0.7f)
                lineToRelative(4.96f, -7.33f)
                curveToRelative(0.17f, -0.27f, 0.5f, -0.39f, 0.8f, -0.3f)
                lineToRelative(8.06f, 2.06f)
                close()
                moveToRelative(-3.46f, -3.48f)
                lineToRelative(-3.97f, -1.01f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.5f, 1.33f)
                lineToRelative(-2.67f, 3.95f)
                verticalLineToRelative(-14.4f)
                lineTo(32.64f, 34.4f)
                close()
                moveTo(13.3f, 8f)
                lineToRelative(2.5f, 2.5f)
                horizontalLineToRelative(23.45f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-0.45f)
                lineToRelative(2.18f, 2.18f)
                arcTo(4.75f, 4.75f, 0f, false, false, 44f, 31.25f)
                verticalLineToRelative(-18.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 39.25f, 8f)
                horizontalLineTo(13.3f)
                close()
            }
        }.build()
        return _CursorHoverOff48!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHoverOff48: ImageVector? = null
