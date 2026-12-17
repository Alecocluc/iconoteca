package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageStack16: ImageVector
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
                verticalLineTo(7f)
                horizontalLineToRelative(2.8f)
                lineToRelative(1.96f, -1.97f)
                curveToRelative(0.69f, -0.68f, 1.8f, -0.68f, 2.48f, 0f)
                lineTo(11.2f, 7f)
                horizontalLineTo(14f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(14f, 8f)
                horizontalLineTo(2f)
                verticalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.54f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, -0.15f)
                lineToRelative(3.12f, -3.12f)
                curveToRelative(0.69f, -0.68f, 1.8f, -0.68f, 2.48f, 0f)
                lineToRelative(3.11f, 3.12f)
                curveToRelative(0.05f, 0.04f, 0.09f, 0.1f, 0.11f, 0.16f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14f, 11.5f)
                verticalLineTo(8f)
                close()
                moveTo(6.2f, 7f)
                horizontalLineToRelative(3.6f)
                lineTo(8.52f, 5.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(6.21f, 7f)
                close()
                moveToRelative(5.1f, 7f)
                horizontalLineTo(4.7f)
                lineToRelative(2.77f, -2.76f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineTo(11.29f, 14f)
                close()
                moveToRelative(1.2f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(11.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
            }
        }.build()
        return _ImageStack16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageStack16: ImageVector? = null
