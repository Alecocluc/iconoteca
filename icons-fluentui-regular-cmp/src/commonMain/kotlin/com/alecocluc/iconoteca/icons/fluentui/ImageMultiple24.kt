package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageMultiple24: ImageVector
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
                moveTo(13.75f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(-7.5f, -6f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(9f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(4.5f, 6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(9f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.23f, -0.04f, 0.45f, -0.13f, 0.65f)
                lineToRelative(-4.58f, -4.29f)
                curveToRelative(-0.87f, -0.8f, -2.21f, -0.8f, -3.08f, 0f)
                lineToRelative(-4.58f, 4.3f)
                curveToRelative(-0.09f, -0.2f, -0.13f, -0.43f, -0.13f, -0.66f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(6.76f, 6.46f)
                lineToRelative(4.5f, 4.21f)
                curveToRelative(-0.16f, 0.05f, -0.33f, 0.08f, -0.51f, 0.08f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.18f, 0f, -0.35f, -0.03f, -0.52f, -0.08f)
                lineToRelative(4.5f, -4.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, 0f)
                close()
                moveTo(8.75f, 21f)
                curveToRelative(-1.15f, 0f, -2.16f, -0.6f, -2.74f, -1.5f)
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
