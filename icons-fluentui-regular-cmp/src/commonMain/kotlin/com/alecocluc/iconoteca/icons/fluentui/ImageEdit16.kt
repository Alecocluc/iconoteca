package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageEdit16: ImageVector
    get() {
        if (_ImageEdit16 != null) {
            return _ImageEdit16!!
        }
        _ImageEdit16 = ImageVector.Builder(
            name = "ImageEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 5.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(1.56f)
                arcToRelative(2.57f, 2.57f, 0f, false, false, -1f, -0.02f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.23f, 0.05f, 0.45f, 0.15f, 0.64f)
                lineTo(6.8f, 8.5f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(0.34f, 0.34f)
                lineToRelative(-0.7f, 0.71f)
                lineToRelative(-0.35f, -0.34f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.99f, 0f)
                lineToRelative(-3.65f, 3.65f)
                curveToRelative(0.2f, 0.1f, 0.42f, 0.15f, 0.65f, 0.15f)
                horizontalLineToRelative(1.8f)
                lineToRelative(-0.25f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(13.26f, 7f)
                arcToRelative(1.56f, 1.56f, 0f, false, false, -0.92f, 0.45f)
                lineToRelative(-4.3f, 4.3f)
                curveToRelative(-0.34f, 0.34f, -0.59f, 0.77f, -0.71f, 1.25f)
                lineToRelative(-0.01f, 0.03f)
                lineToRelative(-0.3f, 1.21f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.73f, 0.74f)
                lineToRelative(1.22f, -0.3f)
                curveToRelative(0.48f, -0.12f, 0.93f, -0.38f, 1.29f, -0.73f)
                lineToRelative(4.28f, -4.29f)
                arcToRelative(1.56f, 1.56f, 0f, false, false, -1.28f, -2.65f)
                close()
            }
        }.build()
        return _ImageEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageEdit16: ImageVector? = null
