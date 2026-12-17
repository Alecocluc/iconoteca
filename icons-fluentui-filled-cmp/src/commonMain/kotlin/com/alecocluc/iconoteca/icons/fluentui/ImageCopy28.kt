package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageCopy28: ImageVector
    get() {
        if (_ImageCopy28 != null) {
            return _ImageCopy28!!
        }
        _ImageCopy28 = ImageVector.Builder(
            name = "ImageCopy28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 6f)
                curveTo(3.6f, 6.59f, 3f, 7.6f, 3f, 8.76f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 2.9f, 2.35f, 5.25f, 5.25f, 5.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.15f, 0f, 2.17f, -0.6f, 2.74f, -1.5f)
                horizontalLineTo(8.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(6.01f)
                close()
                moveToRelative(10.07f, 8.15f)
                lineToRelative(-0.1f, 0.08f)
                lineToRelative(-7.42f, 7.29f)
                curveToRelative(0.5f, 0.3f, 1.08f, 0.48f, 1.7f, 0.48f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.62f, 0f, 1.2f, -0.18f, 1.7f, -0.48f)
                lineToRelative(-7.42f, -7.3f)
                lineToRelative(-0.09f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.77f, -0.07f)
                lineToRelative(-0.1f, 0.06f)
                close()
                moveTo(8.75f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.5f, 6.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.63f, 0.18f, 1.21f, 0.49f, 1.7f)
                lineToRelative(7.43f, -7.3f)
                lineToRelative(0.13f, -0.11f)
                curveToRelative(0.84f, -0.7f, 2.06f, -0.7f, 2.9f, 0f)
                lineToRelative(0.13f, 0.12f)
                lineToRelative(7.43f, 7.3f)
                curveToRelative(0.31f, -0.5f, 0.49f, -1.08f, 0.49f, -1.71f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(8.75f)
                close()
                moveTo(19f, 7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _ImageCopy28!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCopy28: ImageVector? = null
