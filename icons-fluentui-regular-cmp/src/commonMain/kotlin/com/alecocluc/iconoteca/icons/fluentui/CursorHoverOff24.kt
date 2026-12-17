package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorHoverOff24: ImageVector
    get() {
        if (_CursorHoverOff24 != null) {
            return _CursorHoverOff24!!
        }
        _CursorHoverOff24 = ImageVector.Builder(
            name = "CursorHoverOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.05f, 1.05f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 18f)
                horizontalLineTo(9f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, -1f)
                lineTo(10f, 11.06f)
                verticalLineToRelative(10.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.37f, 0.42f)
                lineToRelative(2.46f, -3.58f)
                lineToRelative(4.05f, 0.85f)
                lineToRelative(2.84f, 2.84f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(8.22f, 10.34f)
                lineTo(15.94f, 17f)
                lineToRelative(-2.29f, -0.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.77f, 0.3f)
                lineToRelative(-1.38f, 2.02f)
                verticalLineToRelative(-6.28f)
                close()
                moveToRelative(9f, 2.94f)
                arcToRelative(1f, 1f, 0f, false, true, -0.83f, 0.99f)
                lineToRelative(1.14f, 1.14f)
                arcTo(2.5f, 2.5f, 0f, false, false, 22f, 15.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 19.5f, 4f)
                horizontalLineTo(7.18f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineTo(19.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(9f)
                close()
            }
        }.build()
        return _CursorHoverOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHoverOff24: ImageVector? = null
