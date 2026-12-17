package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CloudWords28: ImageVector
    get() {
        if (_CloudWords28 != null) {
            return _CloudWords28!!
        }
        _CloudWords28 = ImageVector.Builder(
            name = "CloudWords28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF367AF2), start = Offset(2.86f, 8.19f), end = Offset(13.79f, 24.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 5f)
                arcToRelative(7f, 7f, 0f, false, false, -6.93f, 6.02f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.5f, 22f)
                horizontalLineToRelative(13f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0.43f, -10.98f)
                arcTo(7f, 7f, 0f, false, false, 14f, 5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(2f, 12.88f), end = Offset(9.42f, 19.45f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(13f, 16.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(9.48f, 5.79f), end = Offset(11.34f, 15.44f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(14f, 19f)
                arcToRelative(7f, 7f, 0f, true, false, -6.93f, -7.98f)
                lineTo(7.5f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 4.98f, 7.83f)
                curveToRelative(0.49f, 0.11f, 1f, 0.17f, 1.52f, 0.17f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.41f to Color(0xFF2C87F5), 1f to Color(0x002C87F5), center = Offset(7.61f, 16.46f), radius = 8.5274f, tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 19f)
                arcToRelative(7f, 7f, 0f, true, false, -6.93f, -7.98f)
                lineTo(7.5f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 4.98f, 7.83f)
                curveToRelative(0.49f, 0.11f, 1f, 0.17f, 1.52f, 0.17f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(13f, 3.94f), radius = 20.984f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(14f, 5f)
                arcToRelative(7f, 7f, 0f, false, false, -6.93f, 6.02f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.5f, 22f)
                horizontalLineToRelative(13f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0.43f, -10.98f)
                arcTo(7f, 7f, 0f, false, false, 14f, 5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFFFFFFFF), start = Offset(27.33f, 21.67f), end = Offset(18.68f, 0.59f), tileMode = TileMode.Clamp),
                fillAlpha = 0.95f,
            ) {
                moveTo(11.75f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(6f, 16.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(9.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _CloudWords28!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWords28: ImageVector? = null
