package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageShadow20: ImageVector
    get() {
        if (_ImageShadow20 != null) {
            return _ImageShadow20!!
        }
        _ImageShadow20 = ImageVector.Builder(
            name = "ImageShadow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.65f, 0.2f, 1.25f, 0.55f, 1.74f)
                lineTo(6.8f, 8.49f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(4.25f, 4.25f)
                curveToRelative(0.34f, -0.5f, 0.55f, -1.1f, 0.55f, -1.74f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(0f, 12f)
                curveToRelative(-0.65f, 0f, -1.25f, -0.2f, -1.74f, -0.55f)
                lineTo(7.51f, 9.2f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0.98f, 0f)
                lineToRelative(4.25f, 4.25f)
                curveToRelative(-0.5f, 0.34f, -1.1f, 0.55f, -1.74f, 0.55f)
                horizontalLineTo(5f)
                close()
                moveToRelative(6f, -8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-5f, 9f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                verticalLineToRelative(5f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _ImageShadow20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageShadow20: ImageVector? = null
