package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageStack20: ImageVector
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
                verticalLineToRelative(3f)
                horizontalLineToRelative(3.3f)
                lineToRelative(2.46f, -2.47f)
                curveToRelative(0.69f, -0.68f, 1.8f, -0.68f, 2.48f, 0f)
                lineTo(13.7f, 9f)
                horizontalLineTo(17f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(11f, 7f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, true, -2.36f, 2.93f)
                lineToRelative(-3.4f, -3.4f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.48f, 0f)
                lineToRelative(-3.4f, 3.4f)
                arcTo(3f, 3f, 0f, false, true, 3f, 14f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(14f)
                close()
                moveTo(6.7f, 17f)
                horizontalLineToRelative(6.6f)
                lineToRelative(-2.77f, -2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(6.71f, 17f)
                close()
                moveToRelative(1f, -8f)
                horizontalLineToRelative(4.6f)
                lineToRelative(-1.77f, -1.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(7.71f, 9f)
                close()
                moveToRelative(7.8f, -3.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-1f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _ImageStack20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageStack20: ImageVector? = null
