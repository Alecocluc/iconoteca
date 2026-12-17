package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageCopy24: ImageVector
    get() {
        if (_ImageCopy24 != null) {
            return _ImageCopy24!!
        }
        _ImageCopy24 = ImageVector.Builder(
            name = "ImageCopy24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 6f)
                curveTo(3.6f, 6.59f, 3f, 7.6f, 3f, 8.76f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 2.9f, 2.35f, 5.25f, 5.25f, 5.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(1.15f, 0f, 2.17f, -0.6f, 2.74f, -1.5f)
                horizontalLineTo(8.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(6.01f)
                close()
                moveToRelative(4.25f, -3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.5f, 6.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(4.68f, 9.14f)
                lineToRelative(0.1f, 0.07f)
                lineToRelative(4.3f, 4.2f)
                curveToRelative(-0.18f, 0.06f, -0.38f, 0.09f, -0.58f, 0.09f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.03f, -0.58f, -0.1f)
                lineToRelative(4.3f, -4.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.96f, -0.07f)
                close()
                moveTo(8.75f, 4.5f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.2f, -0.04f, 0.4f, -0.1f, 0.6f)
                lineToRelative(-4.33f, -4.21f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3f, -0.12f)
                lineToRelative(-0.14f, 0.12f)
                lineToRelative(-4.33f, 4.2f)
                curveToRelative(-0.06f, -0.18f, -0.1f, -0.38f, -0.1f, -0.59f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
                moveToRelative(6.75f, 2.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _ImageCopy24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCopy24: ImageVector? = null
