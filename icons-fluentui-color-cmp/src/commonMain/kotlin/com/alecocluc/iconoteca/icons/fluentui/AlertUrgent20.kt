package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AlertUrgent20: ImageVector
    get() {
        if (_AlertUrgent20 != null) {
            return _AlertUrgent20!!
        }
        _AlertUrgent20 = ImageVector.Builder(
            name = "AlertUrgent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(9.5f, 15.5f), end = Offset(10.67f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 16f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(14.5f, 14.5f), end = Offset(3.42f, 7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.47f, 12.25f)
                arcToRelative(5.16f, 5.16f, 0f, true, true, 9.42f, -4.2f)
                lineToRelative(1.22f, 2.75f)
                lineToRelative(1.67f, 1.62f)
                curveToRelative(0.38f, 0.37f, 0.27f, 1f, -0.22f, 1.22f)
                lineToRelative(-9.73f, 4.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, -0.65f)
                lineTo(3.68f, 15f)
                lineToRelative(-1.21f, -2.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF5B2AB5), start = Offset(13.36f, 2.68f), end = Offset(17.58f, 11.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.45f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.68f, 1.34f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, 4.22f, 7.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0.06f)
                lineToRelative(0.01f, -0.38f)
                curveToRelative(0f, -3.6f, -2.06f, -6.72f, -5.05f, -8.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF5B2AB5), start = Offset(13.36f, 2.68f), end = Offset(17.58f, 11.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.92f, 4.08f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.82f, 1.26f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 2.4f, 4.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, -0.02f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, -3.08f, -5.57f)
                close()
            }
        }.build()
        return _AlertUrgent20!!
    }

@Suppress("ObjectPropertyName")
private var _AlertUrgent20: ImageVector? = null
