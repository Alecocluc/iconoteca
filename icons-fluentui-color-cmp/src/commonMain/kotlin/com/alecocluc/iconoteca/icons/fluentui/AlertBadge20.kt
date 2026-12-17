package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AlertBadge20: ImageVector
    get() {
        if (_AlertBadge20 != null) {
            return _AlertBadge20!!
        }
        _AlertBadge20 = ImageVector.Builder(
            name = "AlertBadge20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(10.01f, 14.5f), end = Offset(10.01f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 15f)
                arcToRelative(3f, 3f, 0f, true, true, -6.01f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(17.01f, 15f), end = Offset(4.51f, 4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.99f, 2f)
                arcToRelative(5.92f, 5.92f, 0f, false, true, 5.98f, 5.36f)
                lineToRelative(0.02f, 0.22f)
                verticalLineTo(11.4f)
                lineToRelative(0.95f, 2.6f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.01f, 0.09f)
                lineToRelative(0.01f, 0.09f)
                curveToRelative(0f, 0.31f, -0.2f, 0.59f, -0.52f, 0.7f)
                lineToRelative(-0.12f, 0.04f)
                horizontalLineTo(3.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.76f)
                verticalLineToRelative(-0.11f)
                lineToRelative(0.04f, -0.13f)
                lineToRelative(0.95f, -2.59f)
                verticalLineTo(7.57f)
                arcTo(5.9f, 5.9f, 0f, false, true, 10f, 2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.25f to Color(0xFFFFE994), 0.65f to Color(0x00FFE994), center = Offset(15f, 5f), radius = 6.8007f, tileMode = TileMode.Clamp),
                fillAlpha = 0.2f,
            ) {
                moveTo(9.99f, 2f)
                arcToRelative(5.92f, 5.92f, 0f, false, true, 5.98f, 5.36f)
                lineToRelative(0.02f, 0.22f)
                verticalLineTo(11.4f)
                lineToRelative(0.95f, 2.6f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.01f, 0.09f)
                lineToRelative(0.01f, 0.09f)
                curveToRelative(0f, 0.31f, -0.2f, 0.59f, -0.52f, 0.7f)
                lineToRelative(-0.12f, 0.04f)
                horizontalLineTo(3.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.76f)
                verticalLineToRelative(-0.11f)
                lineToRelative(0.04f, -0.13f)
                lineToRelative(0.95f, -2.59f)
                verticalLineTo(7.57f)
                arcTo(5.9f, 5.9f, 0f, false, true, 10f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFB91D6B), start = Offset(13.14f, 3.75f), end = Offset(16.29f, 6.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 7f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _AlertBadge20!!
    }

@Suppress("ObjectPropertyName")
private var _AlertBadge20: ImageVector? = null
