package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TooltipQuoteOff20: ImageVector
    get() {
        if (_TooltipQuoteOff20 != null) {
            return _TooltipQuoteOff20!!
        }
        _TooltipQuoteOff20 = ImageVector.Builder(
            name = "TooltipQuoteOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(10f)
                close()
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                lineToRelative(0.07f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.07f, -0.07f)
                lineTo(14.29f, 15f)
                horizontalLineTo(8.93f)
                lineToRelative(0.55f, -1f)
                horizontalLineToRelative(3.81f)
                lineToRelative(-2.02f, -2.02f)
                lineTo(11f, 12f)
                horizontalLineTo(9.42f)
                lineToRelative(-1.48f, 2.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.88f, 0f)
                lineTo(5.56f, 12f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.37f, 0.1f, -0.72f, 0.28f, -1.01f)
                lineToRelative(-0.13f, -0.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(6.06f, 15f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.02f)
                lineToRelative(0.54f, 1f)
                close()
                moveToRelative(11.44f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.38f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(1.38f)
                close()
                moveTo(11f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -0.14f, 0.74f)
                lineTo(9.64f, 7.52f)
                curveToRelative(0.2f, -0.55f, 0.36f, -1.23f, 0.36f, -2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.38f)
                lineTo(4.12f, 2f)
                horizontalLineTo(11f)
                close()
                moveTo(5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, 0.4f)
                curveToRelative(-0.2f, 0.67f, -0.5f, 1.1f, -0.65f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                arcToRelative(4f, 4f, 0f, false, false, 0.83f, -1.46f)
                lineTo(5f, 5.71f)
                verticalLineToRelative(0.79f)
                close()
            }
        }.build()
        return _TooltipQuoteOff20!!
    }

@Suppress("ObjectPropertyName")
private var _TooltipQuoteOff20: ImageVector? = null
