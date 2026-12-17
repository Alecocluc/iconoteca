package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CloudWords48: ImageVector
    get() {
        if (_CloudWords48 != null) {
            return _CloudWords48!!
        }
        _CloudWords48 = ImageVector.Builder(
            name = "CloudWords48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF367AF2), start = Offset(4.5f, 14.25f), end = Offset(22.08f, 41.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 9f)
                arcToRelative(12f, 12f, 0f, false, false, -11.96f, 11f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                horizontalLineToRelative(25f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                horizontalLineToRelative(-0.54f)
                arcTo(12f, 12f, 0f, false, false, 24f, 9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(3f, 22.91f), end = Offset(14.46f, 33.06f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(20f, 28.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, -17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 17f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(16.19f, 10.35f), end = Offset(19.36f, 26.9f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(24f, 33f)
                arcToRelative(12f, 12f, 0f, true, false, -11.96f, -12.98f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 7.2f, 12f)
                curveToRelative(1.46f, 0.63f, 3.07f, 0.98f, 4.76f, 0.98f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.41f to Color(0xFF2C87F5), 1f to Color(0x002C87F5), center = Offset(12.9769f, 28.647f), radius = 14.6589f, tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 33f)
                arcToRelative(12f, 12f, 0f, true, false, -11.96f, -12.98f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 7.2f, 12f)
                curveToRelative(1.46f, 0.63f, 3.07f, 0.98f, 4.76f, 0.98f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(22.2477f, 7.2536f), radius = 34.9921f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(24f, 9f)
                arcToRelative(12f, 12f, 0f, false, false, -11.96f, 11f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                horizontalLineToRelative(25f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                horizontalLineToRelative(-0.54f)
                arcTo(12f, 12f, 0f, false, false, 24f, 9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFFFFFFFF), start = Offset(47.33f, 38f), end = Offset(32.73f, 1.66f), tileMode = TileMode.Clamp),
                fillAlpha = 0.95f,
            ) {
                moveTo(20.25f, 18f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(10f, 28.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(17.25f, -1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _CloudWords48!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWords48: ImageVector? = null
