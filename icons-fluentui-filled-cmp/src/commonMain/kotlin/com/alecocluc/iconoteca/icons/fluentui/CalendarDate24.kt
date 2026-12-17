package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarDate24: ImageVector
    get() {
        if (_CalendarDate24 != null) {
            return _CalendarDate24!!
        }
        _CalendarDate24 = ImageVector.Builder(
            name = "CalendarDate24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 8.5f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(18f)
                close()
                moveToRelative(-7f, 2.2f)
                curveToRelative(-0.67f, 0f, -1.2f, 0.17f, -1.59f, 0.53f)
                curveToRelative(-0.39f, 0.35f, -0.58f, 0.83f, -0.58f, 1.44f)
                curveToRelative(0f, 0.35f, 0.09f, 0.66f, 0.26f, 0.93f)
                curveToRelative(0.18f, 0.27f, 0.42f, 0.48f, 0.73f, 0.64f)
                curveToRelative(-0.37f, 0.16f, -0.65f, 0.4f, -0.85f, 0.7f)
                curveToRelative(-0.2f, 0.3f, -0.3f, 0.64f, -0.3f, 1.02f)
                curveToRelative(0f, 0.63f, 0.2f, 1.12f, 0.63f, 1.49f)
                curveToRelative(0.43f, 0.37f, 1f, 0.55f, 1.7f, 0.55f)
                reflectiveCurveToRelative(1.27f, -0.18f, 1.69f, -0.55f)
                curveToRelative(0.42f, -0.37f, 0.63f, -0.86f, 0.63f, -1.49f)
                curveToRelative(0f, -0.37f, -0.1f, -0.71f, -0.3f, -1.01f)
                curveToRelative(-0.2f, -0.3f, -0.48f, -0.54f, -0.85f, -0.71f)
                curveToRelative(0.3f, -0.16f, 0.55f, -0.37f, 0.73f, -0.64f)
                curveToRelative(0.18f, -0.27f, 0.27f, -0.58f, 0.27f, -0.93f)
                curveToRelative(0f, -0.6f, -0.2f, -1.09f, -0.59f, -1.44f)
                curveToRelative(-0.39f, -0.36f, -0.92f, -0.53f, -1.58f, -0.53f)
                close()
                moveToRelative(-3.78f, 0.07f)
                horizontalLineToRelative(-0.15f)
                lineToRelative(-2.78f, 1.02f)
                verticalLineToRelative(1f)
                lineToRelative(1.75f, -0.6f)
                verticalLineToRelative(5.71f)
                horizontalLineToRelative(1.18f)
                verticalLineToRelative(-7.13f)
                close()
                moveToRelative(3.77f, 3.96f)
                curveToRelative(0.35f, 0f, 0.62f, 0.1f, 0.83f, 0.32f)
                curveToRelative(0.21f, 0.22f, 0.32f, 0.5f, 0.32f, 0.86f)
                reflectiveCurveToRelative(-0.1f, 0.64f, -0.3f, 0.84f)
                curveToRelative(-0.2f, 0.2f, -0.48f, 0.3f, -0.84f, 0.3f)
                reflectiveCurveToRelative(-0.64f, -0.1f, -0.84f, -0.31f)
                curveToRelative(-0.2f, -0.2f, -0.3f, -0.49f, -0.3f, -0.83f)
                curveToRelative(0f, -0.36f, 0.1f, -0.64f, 0.3f, -0.86f)
                curveToRelative(0.2f, -0.21f, 0.49f, -0.32f, 0.83f, -0.32f)
                close()
                moveToRelative(0f, -3.08f)
                curveToRelative(0.3f, 0f, 0.55f, 0.1f, 0.73f, 0.3f)
                curveToRelative(0.18f, 0.2f, 0.27f, 0.45f, 0.27f, 0.76f)
                curveToRelative(0f, 0.33f, -0.1f, 0.59f, -0.27f, 0.78f)
                arcToRelative(0.93f, 0.93f, 0f, false, true, -0.72f, 0.29f)
                curveToRelative(-0.3f, 0f, -0.54f, -0.1f, -0.72f, -0.3f)
                arcToRelative(1.1f, 1.1f, 0f, false, true, -0.27f, -0.77f)
                curveToRelative(0f, -0.33f, 0.1f, -0.59f, 0.27f, -0.78f)
                arcToRelative(0.93f, 0.93f, 0f, false, true, 0.72f, -0.28f)
                close()
                moveTo(17.76f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
            }
        }.build()
        return _CalendarDate24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarDate24: ImageVector? = null
