package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalculatorArrowClockwise20: ImageVector
    get() {
        if (_CalculatorArrowClockwise20 != null) {
            return _CalculatorArrowClockwise20!!
        }
        _CalculatorArrowClockwise20 = ImageVector.Builder(
            name = "CalculatorArrowClockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineToRelative(11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 18f)
                horizontalLineToRelative(3.77f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -0.64f, -6.07f)
                arcToRelative(1f, 1f, 0f, true, true, 1.17f, -1.52f)
                arcTo(5.48f, 5.48f, 0f, false, true, 16f, 9.19f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 2f)
                close()
                moveToRelative(-6f, 2f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 6.5f)
                verticalLineToRelative(-1f)
                curveTo(6f, 4.67f, 6.67f, 4f, 7.5f, 4f)
                close()
                moveToRelative(0.5f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(9.5f, -1.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.76f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 2f, 3.74f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.7f, -3f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _CalculatorArrowClockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _CalculatorArrowClockwise20: ImageVector? = null
