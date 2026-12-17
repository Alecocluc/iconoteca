package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarPlay24: ImageVector
    get() {
        if (_CalendarPlay24 != null) {
            return _CalendarPlay24!!
        }
        _CalendarPlay24 = ImageVector.Builder(
            name = "CalendarPlay24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.77f)
                curveToRelative(-0.46f, -0.3f, -0.97f, -0.53f, -1.5f, -0.7f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.06f)
                curveToRelative(0.18f, 0.53f, 0.42f, 1.04f, 0.71f, 1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
                moveTo(17.5f, 23f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(-0.9f, -8f)
                curveToRelative(0.11f, 0f, 0.22f, 0.03f, 0.31f, 0.1f)
                lineToRelative(2.81f, 1.84f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.28f, 0.52f)
                arcToRelative(0.65f, 0.65f, 0f, false, true, -0.11f, 0.36f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, -0.16f, 0.16f)
                lineToRelative(-2.8f, 1.92f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, -0.17f, 0.07f)
                arcToRelative(0.55f, 0.55f, 0f, false, true, -0.4f, -0.02f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.18f, -0.13f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, -0.18f, -0.44f)
                verticalLineToRelative(-3.76f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0.37f, -0.57f)
                arcToRelative(0.53f, 0.53f, 0f, false, true, 0.23f, -0.05f)
                close()
            }
        }.build()
        return _CalendarPlay24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPlay24: ImageVector? = null
