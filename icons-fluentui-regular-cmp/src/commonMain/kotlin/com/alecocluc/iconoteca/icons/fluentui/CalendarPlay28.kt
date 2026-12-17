package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarPlay28: ImageVector
    get() {
        if (_CalendarPlay28 != null) {
            return _CalendarPlay28!!
        }
        _CalendarPlay28 = ImageVector.Builder(
            name = "CalendarPlay28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.75f, 3f)
                curveTo(23.55f, 3f, 25f, 4.46f, 25f, 6.25f)
                verticalLineToRelative(8.25f)
                arcToRelative(7.49f, 7.49f, 0f, false, false, -1.5f, -0.88f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(12.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7.37f)
                curveToRelative(0.24f, 0.54f, 0.53f, 1.04f, 0.88f, 1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 21.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(15.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(19f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
                moveTo(20.5f, 27f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveToRelative(-0.9f, -9.4f)
                lineToRelative(4.03f, 2.27f)
                curveToRelative(0.5f, 0.28f, 0.5f, 0.98f, 0f, 1.26f)
                lineTo(19.6f, 23.4f)
                arcToRelative(0.73f, 0.73f, 0f, false, true, -1.1f, -0.63f)
                verticalLineToRelative(-4.54f)
                curveToRelative(0f, -0.56f, 0.6f, -0.91f, 1.1f, -0.63f)
                close()
            }
        }.build()
        return _CalendarPlay28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPlay28: ImageVector? = null
