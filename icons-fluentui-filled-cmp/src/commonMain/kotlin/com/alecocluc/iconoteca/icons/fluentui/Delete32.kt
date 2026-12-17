package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Delete32: ImageVector
    get() {
        if (_Delete32 != null) {
            return _Delete32!!
        }
        _Delete32 = ImageVector.Builder(
            name = "Delete32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 6.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                close()
                moveToRelative(-2f, 0.5f)
                verticalLineToRelative(-0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1.5f)
                lineToRelative(-1.9f, 16.57f)
                arcTo(5f, 5f, 0f, false, true, 19.63f, 30f)
                horizontalLineToRelative(-7.26f)
                arcToRelative(5f, 5f, 0f, false, true, -4.97f, -4.43f)
                lineTo(5.5f, 9f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(2.5f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-10f)
                close()
                moveToRelative(5f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-10f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _Delete32!!
    }

@Suppress("ObjectPropertyName")
private var _Delete32: ImageVector? = null
