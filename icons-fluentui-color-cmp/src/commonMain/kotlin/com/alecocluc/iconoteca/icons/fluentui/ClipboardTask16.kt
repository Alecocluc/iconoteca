package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ClipboardTask16: ImageVector
    get() {
        if (_ClipboardTask16 != null) {
            return _ClipboardTask16!!
        }
        _ClipboardTask16 = ImageVector.Builder(
            name = "ClipboardTask16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(3f, 3.3f), end = Offset(13.44f, 14.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 3.5f)
                curveTo(3f, 2.67f, 3.67f, 2f, 4.5f, 2f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-10f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0A1852), 1f to Color(0x000A1852), center = Offset(8f, 1.28f), radius = 4.162f, tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(3f, 3.5f)
                curveTo(3f, 2.67f, 3.67f, 2f, 4.5f, 2f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-10f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0A1852), 1f to Color(0x000A1852), center = Offset(8f, 2.69f), radius = 2.0238f, tileMode = TileMode.Clamp),
                fillAlpha = 0.4f,
            ) {
                moveTo(3f, 3.5f)
                curveTo(3f, 2.67f, 3.67f, 2f, 4.5f, 2f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE06B), 1f to Color(0xFFFAB500), start = Offset(8f, 1f), end = Offset(8f, 4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 2.5f)
                curveTo(5f, 3.33f, 5.67f, 4f, 6.5f, 4f)
                horizontalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-3f)
                curveTo(5.67f, 1f, 5f, 1.67f, 5f, 2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(12.83f, 13.67f), end = Offset(6.28f, 4.06f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(10.85f, 7.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(7.5f, 9.79f)
                lineTo(6.35f, 8.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                close()
            }
        }.build()
        return _ClipboardTask16!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardTask16: ImageVector? = null
