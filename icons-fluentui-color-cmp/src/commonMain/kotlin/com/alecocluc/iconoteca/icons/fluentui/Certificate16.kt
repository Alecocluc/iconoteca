package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Certificate16: ImageVector
    get() {
        if (_Certificate16 != null) {
            return _Certificate16!!
        }
        _Certificate16 = ImageVector.Builder(
            name = "Certificate16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(1.5f, 3.88f), end = Offset(7.95f, 13.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0f, 0.82f, 0.4f, 1.54f, 1f, 2f)
                verticalLineToRelative(1f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(15.6f, 14.2f), end = Offset(11.22f, 1f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(8.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(15.6f, 14.2f), end = Offset(11.22f, 1f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(4.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF163697), 1f to Color(0xFF29C3FF), center = Offset(4f, 10.31f), radius = 6.3926f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 10.94f)
                verticalLineToRelative(3.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.26f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.52f, -0.03f)
                lineTo(4f, 14.1f)
                lineToRelative(1.22f, 0.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.08f, -0.26f)
                verticalLineToRelative(-3.56f)
                curveToRelative(-0.6f, 0.35f, -1.27f, 0.56f, -2f, 0.56f)
                reflectiveCurveToRelative(-1.4f, -0.21f, -2f, -0.56f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-11.9602f, -14.9967f), radius = 33.4905f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
        }.build()
        return _Certificate16!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate16: ImageVector? = null
