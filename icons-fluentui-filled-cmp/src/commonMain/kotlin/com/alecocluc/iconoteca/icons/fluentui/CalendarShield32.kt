package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarShield32: ImageVector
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
                verticalLineTo(9f)
                horizontalLineToRelative(26f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(29f, 11f)
                horizontalLineTo(3f)
                verticalLineToRelative(13.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(9.47f)
                arcToRelative(9.28f, 9.28f, 0f, false, true, -2.47f, -6.47f)
                verticalLineTo(18.5f)
                arcToRelative(2f, 2f, 0f, false, true, 1.72f, -1.98f)
                arcToRelative(13.55f, 13.55f, 0f, false, false, 5.67f, -2.18f)
                arcToRelative(2f, 2f, 0f, false, true, 2.22f, 0f)
                arcTo(13.59f, 13.59f, 0f, false, false, 29f, 16.39f)
                verticalLineTo(11f)
                close()
                moveToRelative(0f, 6.91f)
                arcToRelative(15.07f, 15.07f, 0f, false, true, -5.72f, -2.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, 0f)
                arcToRelative(15.05f, 15.05f, 0f, false, true, -6.3f, 2.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.42f, 0.5f)
                verticalLineToRelative(4.03f)
                curveToRelative(0f, 2.65f, 1.07f, 4.81f, 3.17f, 6.47f)
                curveToRelative(1f, 0.78f, 2.2f, 1.45f, 3.65f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0f)
                curveToRelative(4.51f, -1.74f, 6.82f, -4.58f, 6.82f, -8.47f)
                verticalLineTo(18.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, -0.5f)
                curveToRelative(-0.2f, -0.02f, -0.38f, -0.05f, -0.57f, -0.09f)
                close()
            }
        }.build()
        return _CalendarShield32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield32: ImageVector? = null
