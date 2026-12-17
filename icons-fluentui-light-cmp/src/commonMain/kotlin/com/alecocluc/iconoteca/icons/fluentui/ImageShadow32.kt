package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ImageShadow32: ImageVector
    get() {
        if (_ImageShadow32 != null) {
            return _ImageShadow32!!
        }
        _ImageShadow32 = ImageVector.Builder(
            name = "ImageShadow32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(6.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 19.5f, 2f)
                horizontalLineToRelative(-13f)
                close()
                moveTo(3f, 6.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 3f)
                horizontalLineToRelative(13f)
                arcTo(3.5f, 3.5f, 0f, false, true, 23f, 6.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.79f, -0.26f, 1.51f, -0.7f, 2.1f)
                lineToRelative(-8.1f, -8.1f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -2.4f, 0f)
                lineToRelative(-8.1f, 8.1f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.7f, -2.1f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(1.4f, 15.8f)
                lineToRelative(8.1f, -8.1f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1f, 0f)
                lineToRelative(8.1f, 8.1f)
                curveToRelative(-0.59f, 0.44f, -1.31f, 0.7f, -2.1f, 0.7f)
                horizontalLineToRelative(-13f)
                curveToRelative(-0.79f, 0f, -1.51f, -0.26f, -2.1f, -0.7f)
                close()
                moveTo(8f, 25.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineToRelative(9f)
                curveToRelative(4.7f, 0f, 8.5f, -3.8f, 8.5f, -8.5f)
                verticalLineToRelative(-9f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 8f)
                verticalLineToRelative(11.5f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _ImageShadow32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageShadow32: ImageVector? = null
