package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LayoutInfographic32: ImageVector
    get() {
        if (_LayoutInfographic32 != null) {
            return _LayoutInfographic32!!
        }
        _LayoutInfographic32 = ImageVector.Builder(
            name = "LayoutInfographic32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
                moveToRelative(-17f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineToRelative(17f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(4f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(7.5f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(4f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-11.5f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(12f, -8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-15f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(15f)
                close()
            }
        }.build()
        return _LayoutInfographic32!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutInfographic32: ImageVector? = null
