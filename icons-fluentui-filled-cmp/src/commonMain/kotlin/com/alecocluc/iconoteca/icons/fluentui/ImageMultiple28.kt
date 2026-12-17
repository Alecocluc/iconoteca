package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageMultiple28: ImageVector
    get() {
        if (_ImageMultiple28 != null) {
            return _ImageMultiple28!!
        }
        _ImageMultiple28 = ImageVector.Builder(
            name = "ImageMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.6f, 1.5f, 2.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineTo(8.75f)
                curveToRelative(-1.15f, 0f, -2.17f, -0.6f, -2.74f, -1.5f)
                horizontalLineToRelative(13.24f)
                arcTo(3.75f, 3.75f, 0f, false, false, 23f, 19.25f)
                verticalLineTo(6.01f)
                close()
                moveToRelative(-10.07f, 8.15f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(7.42f, 7.29f)
                curveToRelative(-0.5f, 0.3f, -1.08f, 0.48f, -1.7f, 0.48f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.62f, 0f, -1.2f, -0.18f, -1.7f, -0.48f)
                lineToRelative(7.42f, -7.3f)
                lineToRelative(0.09f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.77f, -0.07f)
                lineToRelative(0.1f, 0.06f)
                close()
                moveTo(18.75f, 3f)
                curveTo(20.55f, 3f, 22f, 4.46f, 22f, 6.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.63f, -0.18f, 1.21f, -0.49f, 1.7f)
                lineToRelative(-7.43f, -7.3f)
                lineToRelative(-0.13f, -0.11f)
                curveToRelative(-0.84f, -0.7f, -2.06f, -0.7f, -2.9f, 0f)
                lineToRelative(-0.13f, 0.12f)
                lineToRelative(-7.43f, 7.3f)
                curveToRelative(-0.31f, -0.5f, -0.49f, -1.08f, -0.49f, -1.71f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(12.5f)
                close()
                moveTo(16.5f, 7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _ImageMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultiple28: ImageVector? = null
