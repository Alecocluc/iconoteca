package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Send20: ImageVector
    get() {
        if (_Send20 != null) {
            return _Send20!!
        }
        _Send20 = ImageVector.Builder(
            name = "Send20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2052CB), center = Offset(1.5f, 10f), radius = 7f, tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                lineToRelative(-8.12f, 1.77f)
                lineToRelative(0.6f, -2.27f)
                lineToRelative(-0.6f, -2.27f)
                lineTo(11.5f, 9.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3BD5FF), 1f to Color(0xFF0094F0), start = Offset(2f, -4.5f), end = Offset(15.7f, 13.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.72f, 2.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.58f)
                lineToRelative(1.5f, 5.62f)
                curveToRelative(0.05f, 0.19f, 0.2f, 0.33f, 0.4f, 0.36f)
                lineToRelative(6.85f, 1.14f)
                curveToRelative(0.28f, 0.05f, 0.28f, 0.45f, 0f, 0.5f)
                lineToRelative(-6.85f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.36f)
                lineToRelative(-1.5f, 5.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.58f)
                lineToRelative(15f, -7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.9f)
                lineToRelative(-15f, -7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0x00DCF8FF), 0.77f to Color(0xB2FF6CE8), start = Offset(10f, 6.31f), end = Offset(14.16f, 17.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.72f, 2.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.58f)
                lineToRelative(1.5f, 5.62f)
                curveToRelative(0.05f, 0.19f, 0.2f, 0.33f, 0.4f, 0.36f)
                lineToRelative(6.85f, 1.14f)
                curveToRelative(0.28f, 0.05f, 0.28f, 0.45f, 0f, 0.5f)
                lineToRelative(-6.85f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.36f)
                lineToRelative(-1.5f, 5.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.58f)
                lineToRelative(15f, -7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.9f)
                lineToRelative(-15f, -7.5f)
                close()
            }
        }.build()
        return _Send20!!
    }

@Suppress("ObjectPropertyName")
private var _Send20: ImageVector? = null
