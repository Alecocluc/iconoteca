package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CursorHoverOff48: ImageVector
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
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(3.29f, 3.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.41f, 3.32f)
                verticalLineToRelative(18.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(-13.5f)
                curveToRelative(0f, -0.43f, 0.09f, -0.85f, 0.24f, -1.24f)
                lineTo(20f, 21.77f)
                verticalLineToRelative(20.98f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.29f, 0.7f)
                lineToRelative(4.96f, -7.33f)
                curveToRelative(0.17f, -0.27f, 0.5f, -0.39f, 0.8f, -0.3f)
                lineToRelative(8.06f, 2.06f)
                close()
                moveTo(14.56f, 9.25f)
                lineToRelative(25.43f, 25.42f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.77f, -3.42f)
                verticalLineToRelative(-18.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                horizontalLineToRelative(-24.7f)
                close()
            }
        }.build()
        return _CursorHoverOff48!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHoverOff48: ImageVector? = null
