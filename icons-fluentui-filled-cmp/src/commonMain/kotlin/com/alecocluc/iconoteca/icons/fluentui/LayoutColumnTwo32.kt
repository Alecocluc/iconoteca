package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwo32: ImageVector
    get() {
        if (_LayoutColumnTwo32 != null) {
            return _LayoutColumnTwo32!!
        }
        _LayoutColumnTwo32 = ImageVector.Builder(
            name = "LayoutColumnTwo32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineTo(15f)
                verticalLineTo(3f)
                close()
                moveToRelative(2f, 26f)
                horizontalLineToRelative(7.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineTo(17f)
                verticalLineToRelative(26f)
                close()
            }
        }.build()
        return _LayoutColumnTwo32!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwo32: ImageVector? = null
