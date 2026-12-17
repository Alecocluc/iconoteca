package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageMultiple24: ImageVector
    get() {
        if (_ImageMultiple24 != null) {
            return _ImageMultiple24!!
        }
        _ImageMultiple24 = ImageVector.Builder(
            name = "ImageMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(9f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.65f, -0.19f, 1.25f, -0.51f, 1.75f)
                lineToRelative(-5.7f, -5.37f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.09f, 0f)
                lineTo(3.51f, 17f)
                curveTo(3.2f, 16.5f, 3f, 15.9f, 3f, 15.25f)
                verticalLineToRelative(-9f)
                close()
                moveTo(13.75f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(-2.49f, 3.72f)
                lineToRelative(5.65f, 5.33f)
                curveToRelative(-0.49f, 0.28f, -1.06f, 0.45f, -1.66f, 0.45f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.6f, 0f, -1.17f, -0.17f, -1.66f, -0.45f)
                lineToRelative(5.64f, -5.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, 0f)
                close()
                moveTo(8.75f, 21f)
                curveTo(7.6f, 21f, 6.59f, 20.4f, 6f, 19.5f)
                horizontalLineToRelative(9.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(6.01f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.59f, 1.5f, 2.74f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _ImageMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultiple24: ImageVector? = null
