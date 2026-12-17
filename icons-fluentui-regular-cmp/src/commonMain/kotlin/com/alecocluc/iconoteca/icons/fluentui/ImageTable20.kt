package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageTable20: ImageVector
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
                moveTo(11f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                close()
                moveToRelative(1f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineTo(4f)
                horizontalLineTo(7f)
                close()
                moveToRelative(7f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(2f, 3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                close()
                moveToRelative(0f, 7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
                moveToRelative(-3f, 2f)
                verticalLineToRelative(-2f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-7f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(-2f, -3f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(3f, -6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(0.3f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(0.3f)
                verticalLineTo(7f)
                horizontalLineTo(7f)
                close()
                moveToRelative(4.29f, 6f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.98f, 0f)
                lineToRelative(-0.8f, 0.8f)
                horizontalLineToRelative(2.58f)
                close()
            }
        }.build()
        return _ImageTable20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageTable20: ImageVector? = null
