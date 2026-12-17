package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageAltText24: ImageVector
    get() {
        if (_ImageAltText24 != null) {
            return _ImageAltText24!!
        }
        _ImageAltText24 = ImageVector.Builder(
            name = "ImageAltText24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                close()
                moveToRelative(2.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(13.25f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(13f, 9f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(4f)
                verticalLineToRelative(6.75f)
                curveToRelative(0f, 0.63f, 0.18f, 1.21f, 0.49f, 1.7f)
                lineToRelative(6.93f, -6.8f)
                lineToRelative(0.14f, -0.13f)
                curveToRelative(0.83f, -0.7f, 2.05f, -0.7f, 2.89f, 0.01f)
                lineToRelative(0.13f, 0.12f)
                lineToRelative(6.93f, 6.8f)
                curveToRelative(0.31f, -0.49f, 0.49f, -1.07f, 0.49f, -1.7f)
                verticalLineTo(7.25f)
                curveTo(22f, 5.45f, 20.54f, 4f, 18.75f, 4f)
                horizontalLineTo(13f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(3.75f, -2f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
                moveToRelative(-4.28f, 7.72f)
                lineToRelative(0.09f, -0.07f)
                curveToRelative(0.26f, -0.2f, 0.61f, -0.2f, 0.87f, -0.01f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(6.92f, 6.8f)
                curveToRelative(-0.5f, 0.3f, -1.08f, 0.48f, -1.7f, 0.48f)
                horizontalLineTo(7.25f)
                curveToRelative(-0.62f, 0f, -1.2f, -0.18f, -1.7f, -0.48f)
                lineToRelative(6.92f, -6.8f)
                close()
            }
        }.build()
        return _ImageAltText24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAltText24: ImageVector? = null
