package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarArrowRight24: ImageVector
    get() {
        if (_CalendarArrowRight24 != null) {
            return _CalendarArrowRight24!!
        }
        _CalendarArrowRight24 = ImageVector.Builder(
            name = "CalendarArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(6.02f)
                curveToRelative(-0.3f, -0.46f, -0.53f, -0.97f, -0.7f, -1.5f)
                horizontalLineTo(6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.5f, 18f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(2.81f)
                curveToRelative(0.53f, 0.18f, 1.04f, 0.42f, 1.5f, 0.71f)
                verticalLineTo(6f)
                close()
                moveTo(6f, 4.5f)
                horizontalLineToRelative(12f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-15f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(17f, 13f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5.35f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(19.29f, 18f)
                horizontalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, -1.65f)
                close()
            }
        }.build()
        return _CalendarArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowRight24: ImageVector? = null
