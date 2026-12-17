package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalculatorArrowClockwise24: ImageVector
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
                moveTo(7f, 7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                close()
                moveToRelative(2f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(9f)
                close()
                moveToRelative(-0.75f, 8f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(1.25f, 2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(7.25f, 22f)
                horizontalLineToRelative(4.85f)
                arcToRelative(7.03f, 7.03f, 0f, false, true, -1.16f, -1.5f)
                horizontalLineTo(7.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4.91f)
                curveToRelative(0.44f, 0.1f, 0.86f, 0.23f, 1.27f, 0.4f)
                arcToRelative(1.76f, 1.76f, 0f, false, true, 0.23f, -0.28f)
                verticalLineTo(5.25f)
                curveTo(20f, 3.45f, 18.54f, 2f, 16.75f, 2f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 5.25f)
                verticalLineToRelative(13.5f)
                curveTo(4f, 20.55f, 5.46f, 22f, 7.25f, 22f)
                close()
                moveToRelative(14f, -7f)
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
