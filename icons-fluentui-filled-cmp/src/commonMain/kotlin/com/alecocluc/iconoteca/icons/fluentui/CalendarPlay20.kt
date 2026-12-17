package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarPlay20: ImageVector
    get() {
        if (_CalendarPlay20 != null) {
            return _CalendarPlay20!!
        }
        _CalendarPlay20 = ImageVector.Builder(
            name = "CalendarPlay20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7f)
                verticalLineToRelative(2.6f)
                arcTo(5.5f, 5.5f, 0f, false, false, 9.6f, 17f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(-2.5f, -4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(0f, 16f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.74f, -6.55f)
                curveToRelative(0.1f, 0f, 0.18f, 0.03f, 0.26f, 0.08f)
                lineToRelative(2.3f, 1.51f)
                curveToRelative(0.07f, 0.05f, 0.12f, 0.1f, 0.16f, 0.18f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.03f, 0.54f)
                arcToRelative(0.46f, 0.46f, 0f, false, true, -0.13f, 0.13f)
                lineToRelative(-2.3f, 1.57f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.12f, 0.06f)
                arcToRelative(0.45f, 0.45f, 0f, false, true, -0.32f, -0.02f)
                arcToRelative(0.57f, 0.57f, 0f, false, true, -0.16f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, -0.36f)
                verticalLineToRelative(-3.08f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, 0.3f, -0.46f)
                arcToRelative(0.44f, 0.44f, 0f, false, true, 0.18f, -0.05f)
                close()
            }
        }.build()
        return _CalendarPlay20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPlay20: ImageVector? = null
