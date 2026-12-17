package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AlertBadge16: ImageVector
    get() {
        if (_AlertBadge16 != null) {
            return _AlertBadge16!!
        }
        _AlertBadge16 = ImageVector.Builder(
            name = "AlertBadge16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.15f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(8.01f, 11.5f), end = Offset(8.01f, 14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(13.52f, 12f), end = Offset(3.69f, 3.54f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(-0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 12f)
                horizontalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.69f)
                lineToRelative(-0.96f, -2.4f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8f, 2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.25f to Color(0xFFFFE994), 0.65f to Color(0x00FFE994), center = Offset(12.4962f, 4.9924f), radius = 4.6098f, tileMode = TileMode.Clamp),
                fillAlpha = 0.2f,
            ) {
                moveTo(8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(-0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 12f)
                horizontalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.69f)
                lineToRelative(-0.96f, -2.4f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFB91D6B), start = Offset(11.11f, 3.56f), end = Offset(13.46f, 5.44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _AlertBadge16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertBadge16: ImageVector? = null
