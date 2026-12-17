package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CalendarCheckmark24: ImageVector
    get() {
        if (_CalendarCheckmark24 != null) {
            return _CalendarCheckmark24!!
        }
        _CalendarCheckmark24 = ImageVector.Builder(
            name = "CalendarCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(9.43f, 6.5f), end = Offset(14.14f, 20.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21f, 7.5f)
                verticalLineToRelative(10.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(7.5f)
                lineToRelative(9f, -1f)
                lineToRelative(9f, 1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00DCF8FF), 1f to Color(0xB2FF6CE8), start = Offset(13.93f, 12.43f), end = Offset(16.63f, 24.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21f, 7.5f)
                verticalLineToRelative(10.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(7.5f)
                lineToRelative(9f, -1f)
                lineToRelative(9f, 1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.54f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(17.79f, 19.02f), radius = 8.5682f, tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(21f, 7.5f)
                verticalLineToRelative(10.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(7.5f)
                lineToRelative(9f, -1f)
                lineToRelative(9f, 1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(3.72f, 3f), end = Offset(5.36f, 11.54f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(12.39f, 14.06f), end = Offset(19.98f, 21.95f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(15.31f, 15.51f), end = Offset(16.45f, 21.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.85f, 15.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.65f, 1.64f)
                lineToRelative(3.65f, -3.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _CalendarCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmark24: ImageVector? = null
