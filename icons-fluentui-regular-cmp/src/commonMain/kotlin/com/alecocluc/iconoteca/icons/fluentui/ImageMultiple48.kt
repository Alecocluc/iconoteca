package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageMultiple48: ImageVector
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
                arcTo(5.75f, 5.75f, 0f, false, false, 10.75f, 38f)
                horizontalLineToRelative(21.5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 38f, 32.25f)
                verticalLineToRelative(-21.5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 32.25f, 5f)
                horizontalLineToRelative(-21.5f)
                close()
                moveTo(7.5f, 10.75f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(21.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 0.46f, -0.1f, 0.9f, -0.26f, 1.28f)
                lineTo(23.2f, 22.8f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.41f, 0.08f)
                lineTo(7.75f, 33.51f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, -0.25f, -1.26f)
                verticalLineToRelative(-21.5f)
                close()
                moveToRelative(2.03f, 24.51f)
                lineToRelative(11f, -10.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.02f, -0.02f)
                lineToRelative(11.88f, 10.6f)
                curveToRelative(-0.36f, 0.15f, -0.76f, 0.23f, -1.18f, 0.23f)
                horizontalLineToRelative(-21.5f)
                curveToRelative(-0.43f, 0f, -0.84f, -0.08f, -1.22f, -0.24f)
                close()
                moveToRelative(5.72f, 7.24f)
                curveToRelative(-1.97f, 0f, -3.71f, -1f, -4.75f, -2.5f)
                horizontalLineToRelative(21.75f)
                arcTo(7.75f, 7.75f, 0f, false, false, 40f, 32.25f)
                verticalLineTo(10.5f)
                arcToRelative(5.74f, 5.74f, 0f, false, true, 2.5f, 4.75f)
                verticalLineToRelative(17f)
                curveToRelative(0f, 5.66f, -4.59f, 10.25f, -10.25f, 10.25f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(30f, 16f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _ImageMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultiple48: ImageVector? = null
