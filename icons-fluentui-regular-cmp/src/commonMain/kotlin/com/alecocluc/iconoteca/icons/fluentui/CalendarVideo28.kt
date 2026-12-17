package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarVideo28: ImageVector
    get() {
        if (_CalendarVideo28 != null) {
            return _CalendarVideo28!!
        }
        _CalendarVideo28 = ImageVector.Builder(
            name = "CalendarVideo28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 1.25f, 5f)
                verticalLineToRelative(10f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5f, 18.75f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(14.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 15f, 1.25f)
                horizontalLineTo(5f)
                close()
                moveTo(17.25f, 6f)
                horizontalLineTo(2.75f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(10f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(1f)
                close()
                moveTo(8f, 16.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 11.75f, 13f)
                horizontalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22f, 16.74f)
                lineToRelative(3.25f, -2.26f)
                curveToRelative(1.16f, -0.81f, 2.75f, 0.02f, 2.75f, 1.43f)
                verticalLineToRelative(8.18f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.75f, 1.43f)
                lineTo(22f, 23.26f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.25f, 27f)
                horizontalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 8f, 23.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(14f, 4.68f)
                lineToRelative(4.1f, 2.86f)
                curveToRelative(0.17f, 0.12f, 0.4f, 0f, 0.4f, -0.2f)
                verticalLineTo(15.9f)
                curveToRelative(0f, -0.2f, -0.23f, -0.32f, -0.4f, -0.2f)
                lineTo(22f, 18.57f)
                verticalLineToRelative(2.86f)
                close()
                moveTo(11.75f, 14.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _CalendarVideo28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarVideo28: ImageVector? = null
