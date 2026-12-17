package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TooltipQuoteOff16: ImageVector
    get() {
        if (_TooltipQuoteOff16 != null) {
            return _TooltipQuoteOff16!!
        }
        _TooltipQuoteOff16 = ImageVector.Builder(
            name = "TooltipQuoteOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(8f)
                close()
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                lineToRelative(0.07f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.07f, -0.07f)
                lineTo(11.29f, 12f)
                horizontalLineTo(6.93f)
                lineToRelative(0.5f, -1f)
                horizontalLineToRelative(2.86f)
                lineToRelative(-2f, -2f)
                horizontalLineToRelative(-0.98f)
                lineToRelative(-1.36f, 2.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, 0f)
                lineTo(3.7f, 9f)
                horizontalLineToRelative(-0.94f)
                curveTo(1.78f, 9f, 1f, 8.22f, 1f, 7.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.3f, 0.08f, -0.59f, 0.21f, -0.83f)
                lineToRelative(-0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(4.07f, 12f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.07f)
                lineToRelative(0.5f, 1f)
                close()
                moveToRelative(10.43f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.38f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(1.38f)
                close()
                moveTo(8.25f, 1f)
                curveTo(9.22f, 1f, 10f, 1.78f, 10f, 2.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.19f, -0.03f, 0.37f, -0.09f, 0.54f)
                lineTo(7.66f, 5.54f)
                curveToRelative(0.24f, -0.5f, 0.43f, -1.14f, 0.36f, -1.92f)
                lineTo(8f, 3.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.42f)
                lineTo(7.5f, 3f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, 0.4f)
                lineTo(6f, 3.5f)
                verticalLineToRelative(0.38f)
                lineTo(3.12f, 1f)
                horizontalLineToRelative(5.13f)
                close()
                moveTo(3f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(0.03f, -0.02f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, -0.7f, 1.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.78f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1.82f, 1.82f, 0f, false, false, 0.24f, -0.23f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, 0.65f, -0.99f)
                lineTo(3f, 3.71f)
                verticalLineToRelative(0.79f)
                close()
            }
        }.build()
        return _TooltipQuoteOff16!!
    }

@Suppress("ObjectPropertyName")
private var _TooltipQuoteOff16: ImageVector? = null
