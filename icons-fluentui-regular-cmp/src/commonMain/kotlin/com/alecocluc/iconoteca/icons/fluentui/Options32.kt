package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Options32: ImageVector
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
                moveTo(11.5f, 19.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.39f, 3.5f)
                horizontalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(15.89f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -8.78f, 0f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4.11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.39f, -3.5f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(9f, -18f)
                arcTo(4.5f, 4.5f, 0f, false, true, 24.89f, 7f)
                horizontalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4.11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -8.78f, 0f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(13.11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.39f, -3.5f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _Options32!!
    }

@Suppress("ObjectPropertyName")
private var _Options32: ImageVector? = null
