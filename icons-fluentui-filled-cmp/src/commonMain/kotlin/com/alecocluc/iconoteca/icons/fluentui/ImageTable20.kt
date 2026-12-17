package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageTable20: ImageVector
    get() {
        if (_ImageTable20 != null) {
            return _ImageTable20!!
        }
        _ImageTable20 = ImageVector.Builder(
            name = "ImageTable20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                horizontalLineToRelative(3f)
                verticalLineTo(3f)
                close()
                moveTo(3f, 7f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(3f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                close()
                moveToRelative(4f, -1f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(7f, -3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveToRelative(3f, 4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(3f)
                verticalLineTo(7f)
                close()
                moveToRelative(0f, 7f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                close()
                moveToRelative(-4f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-7f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineTo(3f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                close()
                moveTo(7f, 7f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(0.3f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(0.3f)
                verticalLineTo(7f)
                horizontalLineTo(7f)
                close()
                moveToRelative(4f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0.29f, 5f)
                horizontalLineTo(8.71f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0.98f, 0f)
                lineToRelative(0.8f, 0.8f)
                close()
            }
        }.build()
        return _ImageTable20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageTable20: ImageVector? = null
