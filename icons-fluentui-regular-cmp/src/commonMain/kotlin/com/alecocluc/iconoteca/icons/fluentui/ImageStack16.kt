package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageStack16: ImageVector
    get() {
        if (_ImageStack16 != null) {
            return _ImageStack16!!
        }
        _ImageStack16 = ImageVector.Builder(
            name = "ImageStack16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(13f, 7f)
                horizontalLineToRelative(-2.3f)
                lineTo(9.25f, 5.53f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.48f, 0f)
                lineTo(5.3f, 7f)
                horizontalLineTo(3f)
                verticalLineTo(4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                close()
                moveToRelative(0f, 1f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.76f, -0.57f, 1.4f, -1.3f, 1.49f)
                lineToRelative(-2.46f, -2.46f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.48f, 0f)
                lineToRelative(-2.45f, 2.46f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(10f)
                close()
                moveTo(9.3f, 7f)
                horizontalLineTo(6.7f)
                lineToRelative(0.77f, -0.76f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(0.76f, 0.76f)
                close()
                moveToRelative(-0.77f, 4.24f)
                lineTo(10.29f, 13f)
                horizontalLineTo(5.71f)
                lineToRelative(1.76f, -1.76f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(12f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(-0.75f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _ImageStack16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageStack16: ImageVector? = null
