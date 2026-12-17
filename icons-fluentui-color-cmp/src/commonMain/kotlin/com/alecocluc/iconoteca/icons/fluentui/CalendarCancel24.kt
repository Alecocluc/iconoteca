package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CalendarCancel24: ImageVector
    get() {
        if (_CalendarCancel24 != null) {
            return _CalendarCancel24!!
        }
        _CalendarCancel24 = ImageVector.Builder(
            name = "CalendarCancel24",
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
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFCA2134), start = Offset(13.72f, 12.69f), end = Offset(20.94f, 23.34f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(15.5f, 17.7f), end = Offset(17.86f, 20.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.02f, 15.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.71f)
                lineToRelative(1.77f, 1.77f)
                lineToRelative(-1.76f, 1.77f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.77f, -1.76f)
                lineToRelative(1.77f, 1.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-1.76f, -1.77f)
                lineToRelative(1.77f, -1.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.78f, 1.76f)
                lineToRelative(-1.77f, -1.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
            }
        }.build()
        return _CalendarCancel24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCancel24: ImageVector? = null
