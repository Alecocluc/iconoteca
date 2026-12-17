package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageShadow24: ImageVector
    get() {
        if (_ImageShadow24 != null) {
            return _ImageShadow24!!
        }
        _ImageShadow24 = ImageVector.Builder(
            name = "ImageShadow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 5.25f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.64f, 0.19f, 1.24f, 0.5f, 1.74f)
                lineToRelative(5.7f, -5.37f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.1f, 0f)
                lineTo(17f, 16f)
                curveToRelative(0.31f, -0.5f, 0.5f, -1.1f, 0.5f, -1.74f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(7.5f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveToRelative(-7.5f, 9.5f)
                curveToRelative(-0.61f, 0f, -1.18f, -0.17f, -1.67f, -0.46f)
                lineToRelative(5.66f, -5.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.02f, 0f)
                lineToRelative(5.66f, 5.33f)
                curveToRelative(-0.49f, 0.3f, -1.06f, 0.46f, -1.67f, 0.46f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(1.25f, 1.25f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(0.25f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-7f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                close()
            }
        }.build()
        return _ImageShadow24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageShadow24: ImageVector? = null
