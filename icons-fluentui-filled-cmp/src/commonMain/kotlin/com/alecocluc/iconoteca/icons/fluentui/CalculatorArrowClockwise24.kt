package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalculatorArrowClockwise24: ImageVector
    get() {
        if (_CalculatorArrowClockwise24 != null) {
            return _CalculatorArrowClockwise24!!
        }
        _CalculatorArrowClockwise24 = ImageVector.Builder(
            name = "CalculatorArrowClockwise24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.25f)
                curveTo(4f, 3.45f, 5.46f, 2f, 7.25f, 2f)
                horizontalLineToRelative(9.5f)
                curveTo(18.55f, 2f, 20f, 3.46f, 20f, 5.25f)
                verticalLineToRelative(5.03f)
                arcToRelative(1.76f, 1.76f, 0f, false, false, -0.23f, 0.29f)
                arcTo(7f, 7f, 0f, false, false, 12.1f, 22f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineTo(5.25f)
                close()
                moveTo(9f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(0.5f, 8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveTo(8.25f, 18.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(13f, -3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.63f)
                arcTo(6f, 6f, 0f, true, false, 23f, 17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -1.69f, -3.51f)
                horizontalLineToRelative(0.01f)
                verticalLineToRelative(0.01f)
                horizontalLineTo(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.75f)
                close()
            }
        }.build()
        return _CalculatorArrowClockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _CalculatorArrowClockwise24: ImageVector? = null
