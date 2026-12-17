package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Table32: ImageVector
    get() {
        if (_Table32 != null) {
            return _Table32!!
        }
        _Table32 = ImageVector.Builder(
            name = "Table32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveTo(4f, 21f)
                verticalLineToRelative(3.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineTo(11f)
                verticalLineToRelative(-7f)
                horizontalLineTo(4f)
                close()
                moveToRelative(7f, -1f)
                verticalLineToRelative(-8f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(1f, 1f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(8f, -1f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(1f, 1f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(3.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(21f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(7f, -1f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(7f)
                close()
                moveTo(7.5f, 4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(7f)
                verticalLineTo(4f)
                horizontalLineTo(7.5f)
                close()
                moveTo(20f, 4f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(8f)
                verticalLineTo(4f)
                close()
                moveToRelative(1f, 0f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(7f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineTo(21f)
                close()
            }
        }.build()
        return _Table32!!
    }

@Suppress("ObjectPropertyName")
private var _Table32: ImageVector? = null
