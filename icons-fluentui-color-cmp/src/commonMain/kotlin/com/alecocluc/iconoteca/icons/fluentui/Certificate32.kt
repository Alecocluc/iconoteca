package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Certificate32: ImageVector
    get() {
        if (_Certificate32 != null) {
            return _Certificate32!!
        }
        _Certificate32 = ImageVector.Builder(
            name = "Certificate32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(3f, 7.94f), end = Offset(16.77f, 27.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineTo(20f)
                horizontalLineToRelative(0.52f)
                curveToRelative(0.1f, 0.93f, 0.45f, 1.79f, 0.98f, 2.5f)
                verticalLineTo(25f)
                horizontalLineToRelative(23.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(7.25f)
                curveTo(30f, 5.45f, 28.54f, 4f, 26.75f, 4f)
                horizontalLineTo(5.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(31.2f, 30.7f), end = Offset(20.4f, 1.77f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(8f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(9f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF163697), 1f to Color(0xFF29C3FF), center = Offset(7.5f, 22f), radius = 11.421f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 21.86f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -9f, 0f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.53f, 0.85f)
                lineTo(7.5f, 28f)
                lineToRelative(2.97f, 1.85f)
                arcTo(1f, 1f, 0f, false, false, 12f, 29f)
                verticalLineToRelative(-7.14f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-21.7706f, -24.5044f), radius = 61.3992f, tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 19.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
            }
        }.build()
        return _Certificate32!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate32: ImageVector? = null
