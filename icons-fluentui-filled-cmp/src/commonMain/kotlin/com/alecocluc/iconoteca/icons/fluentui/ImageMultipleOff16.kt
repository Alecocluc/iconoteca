package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageMultipleOff16: ImageVector
    get() {
        if (_ImageMultipleOff16 != null) {
            return _ImageMultipleOff16!!
        }
        _ImageMultipleOff16 = ImageVector.Builder(
            name = "ImageMultipleOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.3f, 13.02f)
                lineToRelative(1.85f, 1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.4f, 3.12f)
                curveTo(2.15f, 3.52f, 2f, 4f, 2f, 4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.5f, 0.15f, 0.98f, 0.41f, 1.38f)
                lineTo(5.8f, 7.5f)
                curveToRelative(0.18f, -0.18f, 0.39f, -0.3f, 0.61f, -0.4f)
                lineToRelative(1.1f, 1.1f)
                arcToRelative(0.71f, 0.71f, 0f, false, false, -1f, 0f)
                lineTo(3.12f, 11.6f)
                curveToRelative(0.4f, 0.26f, 0.87f, 0.41f, 1.38f, 0.41f)
                horizontalLineToRelative(5f)
                curveToRelative(0.5f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                lineToRelative(0.72f, 0.71f)
                curveToRelative(-0.59f, 0.44f, -1.31f, 0.7f, -2.1f, 0.7f)
                horizontalLineTo(5f)
                curveToRelative(0.46f, 0.6f, 1.18f, 1f, 2f, 1f)
                horizontalLineToRelative(2.5f)
                curveToRelative(1.06f, 0f, 2.04f, -0.37f, 2.8f, -0.98f)
                close()
                moveToRelative(-0.32f, -3.17f)
                lineTo(4.15f, 2.02f)
                lineTo(4.5f, 2f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.12f, 0f, 0.24f, -0.02f, 0.35f)
                close()
                moveTo(9f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(3.8f, 4.68f)
                lineToRelative(0.76f, 0.76f)
                curveToRelative(0.28f, -0.59f, 0.44f, -1.25f, 0.44f, -1.94f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.41f, -0.07f, 0.8f, -0.2f, 1.18f)
                close()
            }
        }.build()
        return _ImageMultipleOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultipleOff16: ImageVector? = null
