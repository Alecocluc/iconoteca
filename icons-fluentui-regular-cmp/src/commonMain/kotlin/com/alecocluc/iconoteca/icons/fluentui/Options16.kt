package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Options16: ImageVector
    get() {
        if (_Options16 != null) {
            return _Options16!!
        }
        _Options16 = ImageVector.Builder(
            name = "Options16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 9.5f)
                arcTo(2f, 2f, 0f, false, true, 7.94f, 11f)
                horizontalLineToRelative(5.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(7.94f)
                arcToRelative(2f, 2f, 0f, false, true, -3.88f, 0f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(4.06f)
                arcTo(2f, 2f, 0f, false, true, 6f, 9.5f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(4f, -8f)
                arcTo(2f, 2f, 0f, false, true, 11.94f, 4f)
                horizontalLineToRelative(1.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(11.94f)
                arcToRelative(2f, 2f, 0f, false, true, -3.88f, 0f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(8.06f)
                arcTo(2f, 2f, 0f, false, true, 10f, 2.5f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _Options16!!
    }

@Suppress("ObjectPropertyName")
private var _Options16: ImageVector? = null
