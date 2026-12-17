package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BookContacts20: ImageVector
    get() {
        if (_BookContacts20 != null) {
            return _BookContacts20!!
        }
        _BookContacts20 = ImageVector.Builder(
            name = "BookContacts20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 0.72f to Color(0xFF58AAFE), start = Offset(10f, 17f), end = Offset(10f, 15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 15f)
                horizontalLineTo(16f)
                reflectiveCurveToRelative(-0.5f, 0.5f, -0.5f, 1.5f)
                reflectiveCurveToRelative(0.5f, 1f, 0.5f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(8.27f, 4.99f), end = Offset(10.81f, 22.2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 4f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF171155), 1f to Color(0x004A43CB), center = Offset(10f, 12f), radius = 4f, tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 4f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF171155), 1f to Color(0x004A43CB), center = Offset(10.5f, 7.5f), radius = 2f, tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 4f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(14.5f, 19f), end = Offset(2.54f, 0.2f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(10f, 13f)
                curveToRelative(2.14f, 0f, 3f, -0.94f, 3f, -1.88f)
                curveToRelative(0f, -0.62f, -0.58f, -1.12f, -1.29f, -1.12f)
                horizontalLineTo(8.3f)
                curveTo(7.58f, 10f, 7f, 10.5f, 7f, 11.13f)
                curveToRelative(0f, 0.93f, 0.86f, 1.87f, 3f, 1.87f)
                close()
                moveToRelative(1.5f, -5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _BookContacts20!!
    }

@Suppress("ObjectPropertyName")
private var _BookContacts20: ImageVector? = null
