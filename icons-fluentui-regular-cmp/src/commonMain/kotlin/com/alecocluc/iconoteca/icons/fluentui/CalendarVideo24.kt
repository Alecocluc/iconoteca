package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarVideo24: ImageVector
    get() {
        if (_CalendarVideo24 != null) {
            return _CalendarVideo24!!
        }
        _CalendarVideo24 = ImageVector.Builder(
            name = "CalendarVideo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 1.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 1.25f, 4.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(12.5f)
                verticalLineToRelative(2.25f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.44f, 0f, 0.85f, 0.07f, 1.25f, 0.19f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(15.25f, 5.5f)
                horizontalLineTo(2.75f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(9f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(1f)
                close()
                moveTo(9.5f, 10.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.25f, 3.25f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(6f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3.25f, -3.1f)
                lineToRelative(2.47f, 1.8f)
                curveToRelative(1.16f, 0.84f, 2.78f, 0.02f, 2.78f, -1.41f)
                verticalLineToRelative(-7.08f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.78f, -1.41f)
                lineToRelative(-2.47f, 1.8f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.25f, -3.1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(9.25f, 4.95f)
                lineToRelative(3.35f, -2.44f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(7.08f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineToRelative(-3.35f, -2.44f)
                verticalLineToRelative(-2.6f)
                close()
                moveToRelative(-11f, -1.7f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(6f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _CalendarVideo24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarVideo24: ImageVector? = null
