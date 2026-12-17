package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TooltipQuoteOff12: ImageVector
    get() {
        if (_TooltipQuoteOff12 != null) {
            return _TooltipQuoteOff12!!
        }
        _TooltipQuoteOff12 = ImageVector.Builder(
            name = "TooltipQuoteOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.07f, 11f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.07f)
                lineToRelative(0.5f, 1f)
                close()
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.12f, 0.2f)
                lineToRelative(0.03f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(6.93f)
                lineToRelative(0.5f, -1f)
                horizontalLineToRelative(1.86f)
                lineTo(7.3f, 8.01f)
                lineToRelative(-1.35f, 2.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, 0f)
                lineTo(3.7f, 8f)
                horizontalLineToRelative(-0.94f)
                curveTo(1.78f, 8f, 1f, 7.22f, 1f, 6.25f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.3f, 0.08f, -0.59f, 0.21f, -0.83f)
                lineToRelative(-0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(8.25f, 1f)
                curveTo(9.22f, 1f, 10f, 1.78f, 10f, 2.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.45f, -0.17f, 0.86f, -0.45f, 1.17f)
                lineToRelative(-2.11f, -2.1f)
                lineToRelative(0.03f, -0.03f)
                curveToRelative(0.33f, -0.42f, 0.65f, -1.06f, 0.49f, -1.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.4f)
                lineTo(7.46f, 3f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.38f)
                lineTo(3.12f, 1f)
                horizontalLineToRelative(5.13f)
                close()
                moveTo(3.79f, 4.5f)
                arcToRelative(1.59f, 1.59f, 0f, false, true, -0.42f, 0.47f)
                lineToRelative(-0.1f, 0.08f)
                lineToRelative(-0.02f, 0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.42f, 0.9f)
                lineToRelative(0.09f, -0.05f)
                arcToRelative(3.03f, 3.03f, 0f, false, false, 0.7f, -0.64f)
                lineToRelative(0.05f, -0.06f)
                lineToRelative(-0.72f, -0.72f)
                close()
                moveTo(3f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.73f, 0.44f)
                lineTo(3f, 3.71f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _TooltipQuoteOff12!!
    }

@Suppress("ObjectPropertyName")
private var _TooltipQuoteOff12: ImageVector? = null
