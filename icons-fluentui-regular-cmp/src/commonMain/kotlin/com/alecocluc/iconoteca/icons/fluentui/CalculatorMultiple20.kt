package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalculatorMultiple20: ImageVector
    get() {
        if (_CalculatorMultiple20 != null) {
            return _CalculatorMultiple20!!
        }
        _CalculatorMultiple20 = ImageVector.Builder(
            name = "CalculatorMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1f, 1.75f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(11f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1f, 1.75f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(5f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1f, 1.75f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(5.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 4.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 16f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(4f, 4.5f)
                curveTo(4f, 3.67f, 4.67f, 3f, 5.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 13.5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(7.5f, 18f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-9f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _CalculatorMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _CalculatorMultiple20: ImageVector? = null
