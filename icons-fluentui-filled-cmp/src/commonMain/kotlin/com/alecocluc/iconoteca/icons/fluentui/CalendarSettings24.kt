package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarSettings24: ImageVector
    get() {
        if (_CalendarSettings24 != null) {
            return _CalendarSettings24!!
        }
        _CalendarSettings24 = ImageVector.Builder(
            name = "CalendarSettings24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 8.5f)
                verticalLineToRelative(3.52f)
                arcTo(6.5f, 6.5f, 0f, false, false, 12.02f, 21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(18f)
                close()
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-3.47f, 10.98f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, 2.5f)
                lineToRelative(-0.58f, 0.14f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, 0f, 1.8f)
                lineToRelative(0.54f, 0.13f)
                arcToRelative(2f, 2f, 0f, false, true, 1.45f, 2.51f)
                lineToRelative(-0.18f, 0.64f)
                curveToRelative(0.43f, 0.38f, 0.93f, 0.7f, 1.48f, 0.92f)
                lineToRelative(0.5f, -0.52f)
                arcToRelative(2f, 2f, 0f, false, true, 2.9f, 0f)
                lineToRelative(0.5f, 0.52f)
                arcToRelative(5.28f, 5.28f, 0f, false, false, 1.47f, -0.9f)
                lineToRelative(-0.2f, -0.7f)
                arcToRelative(2f, 2f, 0f, false, true, 1.45f, -2.5f)
                lineToRelative(0.58f, -0.14f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, 0f, -1.8f)
                lineToRelative(-0.55f, -0.13f)
                arcToRelative(2f, 2f, 0f, false, true, -1.45f, -2.51f)
                lineToRelative(0.2f, -0.63f)
                curveToRelative(-0.45f, -0.39f, -0.95f, -0.7f, -1.5f, -0.93f)
                lineToRelative(-0.49f, 0.52f)
                arcToRelative(2f, 2f, 0f, false, true, -2.9f, 0f)
                lineToRelative(-0.5f, -0.52f)
                curveToRelative(-0.54f, 0.22f, -1.04f, 0.53f, -1.48f, 0.91f)
                lineToRelative(0.2f, 0.69f)
                close()
                moveTo(17.5f, 19f)
                curveToRelative(-0.8f, 0f, -1.45f, -0.67f, -1.45f, -1.5f)
                reflectiveCurveTo(16.7f, 16f, 17.5f, 16f)
                curveToRelative(0.8f, 0f, 1.45f, 0.67f, 1.45f, 1.5f)
                reflectiveCurveTo(18.3f, 19f, 17.5f, 19f)
                close()
            }
        }.build()
        return _CalendarSettings24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarSettings24: ImageVector? = null
