package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ImageCopy32: ImageVector
    get() {
        if (_ImageCopy32 != null) {
            return _ImageCopy32!!
        }
        _ImageCopy32 = ImageVector.Builder(
            name = "ImageCopy32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 10.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveTo(23.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, true, 28f, 8.5f)
                verticalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6f, 21.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 10.5f, 4f)
                horizontalLineToRelative(13f)
                close()
                moveTo(27f, 8.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 23.5f, 5f)
                horizontalLineToRelative(-13f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7f, 8.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.79f, 0.26f, 1.51f, 0.7f, 2.1f)
                lineToRelative(8.1f, -8.1f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(8.1f, 8.1f)
                curveToRelative(0.44f, -0.59f, 0.7f, -1.31f, 0.7f, -2.1f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(-1.4f, 15.8f)
                lineToRelative(-8.1f, -8.1f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -1f, 0f)
                lineToRelative(-8.1f, 8.1f)
                curveToRelative(0.59f, 0.44f, 1.31f, 0.7f, 2.1f, 0.7f)
                horizontalLineToRelative(13f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                close()
                moveTo(23.33f, 28f)
                curveToRelative(-0.77f, 0.63f, -1.76f, 1f, -2.83f, 1f)
                horizontalLineToRelative(-10f)
                arcTo(7.5f, 7.5f, 0f, false, true, 3f, 21.5f)
                verticalLineToRelative(-10f)
                curveToRelative(0f, -1.07f, 0.37f, -2.06f, 1f, -2.83f)
                verticalLineTo(21.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                horizontalLineToRelative(12.83f)
                close()
            }
        }.build()
        return _ImageCopy32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCopy32: ImageVector? = null
