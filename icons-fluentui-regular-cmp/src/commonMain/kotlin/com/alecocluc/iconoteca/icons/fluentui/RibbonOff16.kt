package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RibbonOff16: ImageVector
    get() {
        if (_RibbonOff16 != null) {
            return _RibbonOff16!!
        }
        _RibbonOff16 = ImageVector.Builder(
            name = "RibbonOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.38f, 4.09f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(11f, 11.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.43f)
                lineTo(8f, 13.58f)
                lineToRelative(-2.24f, 1.35f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 14.5f)
                verticalLineTo(10f)
                arcToRelative(5f, 5f, 0f, false, true, -1.62f, -5.91f)
                close()
                moveToRelative(6.53f, 6.53f)
                arcTo(4.98f, 4.98f, 0f, false, true, 6f, 10.58f)
                verticalLineToRelative(3.04f)
                lineToRelative(1.74f, -1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.52f, 0f)
                lineTo(10f, 13.62f)
                verticalLineTo(10.7f)
                lineToRelative(-0.09f, -0.09f)
                close()
                moveToRelative(-0.78f, -0.78f)
                lineTo(4.16f, 4.87f)
                arcToRelative(4f, 4f, 0f, false, false, 4.97f, 4.97f)
                close()
                moveTo(12f, 6f)
                curveToRelative(0f, 1.07f, -0.42f, 2.05f, -1.11f, 2.77f)
                lineToRelative(0.7f, 0.7f)
                arcTo(4.98f, 4.98f, 0f, false, false, 8f, 1f)
                curveToRelative(-1.35f, 0f, -2.57f, 0.53f, -3.47f, 1.4f)
                lineToRelative(0.7f, 0.71f)
                arcTo(3.99f, 3.99f, 0f, false, true, 12f, 6f)
                close()
            }
        }.build()
        return _RibbonOff16!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonOff16: ImageVector? = null
