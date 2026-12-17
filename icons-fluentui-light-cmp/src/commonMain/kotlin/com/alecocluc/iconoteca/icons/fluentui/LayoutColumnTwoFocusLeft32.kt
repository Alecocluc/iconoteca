package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.LayoutColumnTwoFocusLeft32: ImageVector
    get() {
        if (_LayoutColumnTwoFocusLeft32 != null) {
            return _LayoutColumnTwoFocusLeft32!!
        }
        _LayoutColumnTwoFocusLeft32 = ImageVector.Builder(
            name = "LayoutColumnTwoFocusLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 24.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                close()
                moveTo(16f, 28f)
                verticalLineTo(4f)
                horizontalLineToRelative(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 28f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(16f)
                close()
            }
        }.build()
        return _LayoutColumnTwoFocusLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoFocusLeft32: ImageVector? = null
