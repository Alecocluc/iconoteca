package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Options32: ImageVector
    get() {
        if (_Options32 != null) {
            return _Options32!!
        }
        _Options32 = ImageVector.Builder(
            name = "Options32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.47f, 4f)
                horizontalLineTo(29.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(15.97f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -8.94f, 0f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4.53f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.47f, -4f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(9f, -16f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.47f, 4f)
                horizontalLineToRelative(4.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4.53f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -8.94f, 0f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(13.53f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.47f, -4f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _Options32!!
    }

@Suppress("ObjectPropertyName")
private var _Options32: ImageVector? = null
