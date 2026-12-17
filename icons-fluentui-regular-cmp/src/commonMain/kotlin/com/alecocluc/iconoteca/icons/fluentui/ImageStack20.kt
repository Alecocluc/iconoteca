package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageStack20: ImageVector
    get() {
        if (_ImageStack20 != null) {
            return _ImageStack20!!
        }
        _ImageStack20 = ImageVector.Builder(
            name = "ImageStack20",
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
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(7.7f, 13f)
                lineToRelative(-2.46f, -2.47f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.48f, 0f)
                lineTo(6.3f, 16f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-0.3f)
                close()
                moveToRelative(-6f, 0f)
                lineToRelative(1.77f, -1.76f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineTo(12.29f, 16f)
                horizontalLineTo(7.71f)
                close()
                moveTo(16f, 9f)
                horizontalLineToRelative(-2.8f)
                lineToRelative(-1.96f, -1.97f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.48f, 0f)
                lineTo(6.8f, 9f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3f)
                close()
                moveTo(8.2f, 9f)
                lineToRelative(1.27f, -1.26f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineTo(11.79f, 9f)
                horizontalLineTo(8.21f)
                close()
                moveTo(15f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-1f, 7.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _ImageStack20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageStack20: ImageVector? = null
