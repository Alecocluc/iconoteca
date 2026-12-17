package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarShield32: ImageVector
    get() {
        if (_CalendarShield32 != null) {
            return _CalendarShield32!!
        }
        _CalendarShield32 = ImageVector.Builder(
            name = "CalendarShield32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(9.47f)
                arcToRelative(9.87f, 9.87f, 0f, false, true, -1.42f, -2f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(4.82f)
                curveToRelative(0.65f, 0.24f, 1.32f, 0.43f, 2f, 0.57f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(29f, 17.91f)
                lineToRelative(0.57f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, 0.49f)
                verticalLineToRelative(4.03f)
                curveToRelative(0f, 3.9f, -2.3f, 6.73f, -6.82f, 8.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0f)
                arcToRelative(13.96f, 13.96f, 0f, false, true, -3.65f, -2f)
                arcTo(7.86f, 7.86f, 0f, false, true, 16f, 22.53f)
                verticalLineTo(18.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, -0.5f)
                arcToRelative(15.05f, 15.05f, 0f, false, false, 6.3f, -2.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.55f, 0f)
                arcTo(15.3f, 15.3f, 0f, false, false, 29f, 17.91f)
                close()
                moveTo(5f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                verticalLineTo(9f)
                horizontalLineTo(5f)
                verticalLineTo(7.5f)
                close()
            }
        }.build()
        return _CalendarShield32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield32: ImageVector? = null
