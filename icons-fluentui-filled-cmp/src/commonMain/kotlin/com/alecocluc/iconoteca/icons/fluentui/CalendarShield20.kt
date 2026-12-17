package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarShield20: ImageVector
    get() {
        if (_CalendarShield20 != null) {
            return _CalendarShield20!!
        }
        _CalendarShield20 = ImageVector.Builder(
            name = "CalendarShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7f)
                verticalLineToRelative(1.61f)
                curveToRelative(-0.2f, -0.04f, -0.41f, -0.1f, -0.61f, -0.18f)
                curveToRelative(-0.46f, -0.2f, -0.92f, -0.52f, -1.38f, -1f)
                arcTo(1.39f, 1.39f, 0f, false, false, 14f, 7f)
                horizontalLineTo(17f)
                close()
                moveTo(3f, 7f)
                horizontalLineToRelative(11f)
                curveToRelative(-0.36f, 0f, -0.73f, 0.14f, -1f, 0.43f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.6f, 1.24f)
                curveToRelative(-0.81f, 0f, -1.4f, 0.67f, -1.4f, 1.41f)
                verticalLineToRelative(2.8f)
                arcTo(6.49f, 6.49f, 0f, false, false, 10.53f, 17f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7f)
                close()
                moveToRelative(11.5f, -4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveTo(16f, 9.35f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, 1.6f, 0.32f)
                curveToRelative(0.2f, 0f, 0.35f, 0.14f, 0.4f, 0.33f)
                verticalLineToRelative(2.58f)
                curveToRelative(0f, 2.69f, -1.31f, 4.51f, -3.87f, 5.4f)
                arcToRelative(0.39f, 0.39f, 0f, false, true, -0.26f, 0f)
                arcTo(6.66f, 6.66f, 0f, false, true, 12f, 17f)
                curveToRelative(-0.39f, -0.3f, -0.72f, -0.63f, -0.99f, -1f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -1f, -3.15f)
                lineToRelative(-0.01f, -0.27f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, 0.4f, -0.41f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.32f, -1.55f)
                arcToRelative(0.39f, 0.39f, 0f, false, true, 0.56f, 0f)
                curveToRelative(0.54f, 0.57f, 1.11f, 0.97f, 1.72f, 1.23f)
                close()
            }
        }.build()
        return _CalendarShield20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield20: ImageVector? = null
