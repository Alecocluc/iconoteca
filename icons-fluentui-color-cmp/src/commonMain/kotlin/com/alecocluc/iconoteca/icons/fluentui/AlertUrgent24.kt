package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AlertUrgent24: ImageVector
    get() {
        if (_AlertUrgent24 != null) {
            return _AlertUrgent24!!
        }
        _AlertUrgent24 = ImageVector.Builder(
            name = "AlertUrgent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(11.44f, 18.19f), end = Offset(12.76f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.25f, 18.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(17.26f, 16.64f), end = Offset(4.82f, 8.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.71f, 6.52f)
                arcToRelative(5.82f, 5.82f, 0f, false, true, 7.6f, 2.74f)
                lineToRelative(0.1f, 0.21f)
                lineToRelative(1.29f, 2.9f)
                lineToRelative(1.7f, 1.46f)
                curveToRelative(0.09f, 0.08f, 0.17f, 0.18f, 0.26f, 0.33f)
                lineToRelative(0.06f, 0.11f)
                curveToRelative(0.28f, 0.63f, 0f, 1.37f, -0.64f, 1.65f)
                lineTo(6.76f, 20.49f)
                arcTo(1.25f, 1.25f, 0f, false, true, 5f, 19.35f)
                verticalLineTo(17f)
                lineToRelative(-1.24f, -2.79f)
                arcToRelative(5.82f, 5.82f, 0f, false, true, 2.95f, -7.7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF5B2AB5), start = Offset(16.3f, 3.52f), end = Offset(20.98f, 14.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.86f, 2.1f)
                arcToRelative(11.72f, 11.72f, 0f, false, true, 4.68f, 4.38f)
                arcTo(11.72f, 11.72f, 0f, false, true, 22f, 12.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, -0.04f)
                curveToRelative(0.05f, -2.1f, -0.37f, -3.92f, -1.26f, -5.46f)
                arcToRelative(10.23f, 10.23f, 0f, false, false, -4.1f, -3.82f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.72f, -1.32f)
                close()
                moveToRelative(-0.24f, 3.6f)
                curveToRelative(0.97f, 0.52f, 1.75f, 1.29f, 2.32f, 2.28f)
                curveToRelative(0.57f, 1f, 0.85f, 2.05f, 0.82f, 3.15f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, -0.03f)
                curveToRelative(0.02f, -0.82f, -0.18f, -1.6f, -0.62f, -2.37f)
                arcToRelative(4.42f, 4.42f, 0f, false, false, -1.73f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.71f, -1.32f)
                close()
            }
        }.build()
        return _AlertUrgent24!!
    }

@Suppress("ObjectPropertyName")
private var _AlertUrgent24: ImageVector? = null
