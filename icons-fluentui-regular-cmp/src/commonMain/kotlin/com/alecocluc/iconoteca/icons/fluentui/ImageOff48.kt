package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageOff48: ImageVector
    get() {
        if (_ImageOff48 != null) {
            return _ImageOff48!!
        }
        _ImageOff48 = ImageVector.Builder(
            name = "ImageOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(39.2f, 40.96f)
                lineToRelative(2.67f, 2.67f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineTo(7.04f, 8.8f)
                arcTo(6.22f, 6.22f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveToRelative(1.27f, 0f, 2.46f, -0.38f, 3.45f, -1.04f)
                close()
                moveToRelative(-1.83f, -1.83f)
                curveToRelative(-0.5f, 0.24f, -1.04f, 0.37f, -1.62f, 0.37f)
                horizontalLineToRelative(-23.5f)
                curveToRelative(-0.58f, 0f, -1.13f, -0.13f, -1.62f, -0.37f)
                lineToRelative(12.49f, -12.48f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(12.49f, 12.48f)
                close()
                moveTo(22.38f, 24.15f)
                curveToRelative(-0.37f, 0.18f, -0.72f, 0.42f, -1.03f, 0.73f)
                lineTo(8.87f, 37.37f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, -0.37f, -1.62f)
                verticalLineToRelative(-23.5f)
                curveToRelative(0f, -0.58f, 0.13f, -1.13f, 0.37f, -1.62f)
                lineToRelative(13.51f, 13.52f)
                close()
                moveTo(42f, 35.75f)
                curveToRelative(0f, 0.5f, -0.06f, 1f, -0.18f, 1.48f)
                lineTo(39.5f, 34.9f)
                verticalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(13.1f)
                lineToRelative(-2.33f, -2.32f)
                curveToRelative(0.48f, -0.12f, 0.97f, -0.18f, 1.48f, -0.18f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                close()
                moveTo(32.5f, 17.5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
                moveToRelative(2.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
        }.build()
        return _ImageOff48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff48: ImageVector? = null
