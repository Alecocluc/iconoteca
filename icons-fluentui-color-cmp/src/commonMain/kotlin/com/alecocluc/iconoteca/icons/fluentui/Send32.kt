package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Send32: ImageVector
    get() {
        if (_Send32 != null) {
            return _Send32!!
        }
        _Send32 = ImageVector.Builder(
            name = "Send32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2052CB), center = Offset(0.02f, 16f), radius = 13.9839f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(4.66f, 20f)
                lineToRelative(1.29f, -4f)
                lineToRelative(-1.29f, -4f)
                lineToRelative(16.1f, 3.02f)
                curveToRelative(1.08f, 0.2f, 1.08f, 1.76f, 0f, 1.96f)
                lineTo(4.66f, 20f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3BD5FF), 1f to Color(0xFF0094F0), start = Offset(2f, -9.37f), end = Offset(25.98f, 22.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.18f, 2.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 1.8f)
                lineToRelative(2.85f, 8.89f)
                arcToRelative(1f, 1f, 0f, false, false, 0.8f, 0.68f)
                lineToRelative(11.86f, 1.98f)
                curveToRelative(0.56f, 0.09f, 0.56f, 0.89f, 0f, 0.98f)
                lineTo(5.72f, 18.47f)
                arcToRelative(1f, 1f, 0f, false, false, -0.78f, 0.68f)
                lineToRelative(-2.86f, 8.89f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 1.8f)
                lineToRelative(24.99f, -12.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.68f)
                lineToRelative(-25f, -12.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0x00DCF8FF), 0.77f to Color(0xB2FF6CE8), start = Offset(16f, 9.55f), end = Offset(23.28f, 29.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.18f, 2.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 1.8f)
                lineToRelative(2.85f, 8.89f)
                arcToRelative(1f, 1f, 0f, false, false, 0.8f, 0.68f)
                lineToRelative(11.86f, 1.98f)
                curveToRelative(0.56f, 0.09f, 0.56f, 0.89f, 0f, 0.98f)
                lineTo(5.72f, 18.47f)
                arcToRelative(1f, 1f, 0f, false, false, -0.78f, 0.68f)
                lineToRelative(-2.86f, 8.89f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 1.8f)
                lineToRelative(24.99f, -12.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.68f)
                lineToRelative(-25f, -12.5f)
                close()
            }
        }.build()
        return _Send32!!
    }

@Suppress("ObjectPropertyName")
private var _Send32: ImageVector? = null
