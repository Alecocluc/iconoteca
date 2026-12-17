package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageMultiple48: ImageVector
    get() {
        if (_ImageMultiple48 != null) {
            return _ImageMultiple48!!
        }
        _ImageMultiple48 = ImageVector.Builder(
            name = "ImageMultiple48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 5f, 10.75f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 1.14f, 0.33f, 2.2f, 0.9f, 3.1f)
                lineTo(18.8f, 22.9f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.44f, -0.07f)
                lineToRelative(13.84f, 12.55f)
                curveToRelative(0.59f, -0.9f, 0.93f, -1.98f, 0.93f, -3.13f)
                verticalLineToRelative(-21.5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 32.25f, 5f)
                horizontalLineToRelative(-21.5f)
                close()
                moveToRelative(24.54f, 32.13f)
                lineTo(21.55f, 24.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, 0.02f)
                lineTo(7.68f, 37.11f)
                curveToRelative(0.89f, 0.56f, 1.94f, 0.89f, 3.07f, 0.89f)
                horizontalLineToRelative(21.5f)
                curveToRelative(1.11f, 0f, 2.16f, -0.32f, 3.04f, -0.87f)
                close()
                moveTo(30f, 16f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(15.25f, 42.5f)
                curveToRelative(-1.97f, 0f, -3.71f, -1f, -4.75f, -2.5f)
                horizontalLineToRelative(21.75f)
                arcTo(7.75f, 7.75f, 0f, false, false, 40f, 32.25f)
                verticalLineTo(10.5f)
                arcToRelative(5.74f, 5.74f, 0f, false, true, 2.5f, 4.75f)
                verticalLineToRelative(17f)
                curveToRelative(0f, 5.66f, -4.59f, 10.25f, -10.25f, 10.25f)
                horizontalLineToRelative(-17f)
                close()
            }
        }.build()
        return _ImageMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultiple48: ImageVector? = null
