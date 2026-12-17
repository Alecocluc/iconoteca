package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LaptopOff16: ImageVector
    get() {
        if (_LaptopOff16 != null) {
            return _LaptopOff16!!
        }
        _LaptopOff16 = ImageVector.Builder(
            name = "LaptopOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(12.29f, 13f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(8.8f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 9.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.49f, 0.23f, -0.92f, 0.6f, -1.2f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(11.5f, 4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.38f, -0.15f, 0.73f, -0.38f, 1f)
                lineToRelative(-0.71f, -0.71f)
                arcTo(0.5f, 0.5f, 0f, false, false, 12f, 9.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(7.12f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(5.38f)
                close()
                moveTo(4.33f, 5.03f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4f, 5.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.8f)
                lineTo(4.32f, 5.03f)
                close()
            }
        }.build()
        return _LaptopOff16!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopOff16: ImageVector? = null
