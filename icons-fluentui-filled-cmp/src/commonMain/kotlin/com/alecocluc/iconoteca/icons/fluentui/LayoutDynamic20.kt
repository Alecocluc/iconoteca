package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutDynamic20: ImageVector
    get() {
        if (_LayoutDynamic20 != null) {
            return _LayoutDynamic20!!
        }
        _LayoutDynamic20 = ImageVector.Builder(
            name = "LayoutDynamic20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 17f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(10f, -3f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(1f)
                close()
                moveTo(7f, 12f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(7f, -9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _LayoutDynamic20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutDynamic20: ImageVector? = null
