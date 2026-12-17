package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CursorHoverOff24: ImageVector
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
                verticalLineToRelative(-7.25f)
                curveToRelative(0f, -0.2f, 0.04f, -0.4f, 0.1f, -0.59f)
                lineToRelative(0.9f, 0.9f)
                verticalLineToRelative(10.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.37f, 0.42f)
                lineToRelative(2.46f, -3.58f)
                lineToRelative(4.05f, 0.85f)
                lineToRelative(2.84f, 2.84f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(7.18f, 4f)
                lineToRelative(13.63f, 13.63f)
                arcTo(2.5f, 2.5f, 0f, false, false, 22f, 15.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 19.5f, 4f)
                horizontalLineTo(7.18f)
                close()
            }
        }.build()
        return _CursorHoverOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHoverOff24: ImageVector? = null
