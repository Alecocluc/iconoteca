package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Send24: ImageVector
    get() {
        if (_Send24 != null) {
            return _Send24!!
        }
        _Send24 = ImageVector.Builder(
            name = "Send24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2052CB), center = Offset(1.5f, 12f), radius = 8.0063f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5.57f, 12f)
                lineTo(4.45f, 9f)
                lineToRelative(9.14f, 2.02f)
                curveToRelative(1.04f, 0.24f, 1.04f, 1.72f, 0f, 1.96f)
                lineTo(4.45f, 15f)
                lineToRelative(1.12f, -3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3BD5FF), 1f to Color(0xFF0094F0), start = Offset(2.25f, -5.68f), end = Offset(18.95f, 16.52f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(12.81f, 12.2f)
                lineToRelative(-7.53f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, 0.32f)
                lineToRelative(-2.6f, 6.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.03f, 0.94f)
                lineToRelative(18f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.34f)
                lineToRelative(-18f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, 0.94f)
                lineToRelative(2.6f, 6.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, 0.32f)
                lineToRelative(7.53f, 1.25f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0f, 0.4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0x00DCF8FF), 0.77f to Color(0xB2FF6CE8), start = Offset(12f, 7.5f), end = Offset(17.07f, 21.23f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(12.81f, 12.2f)
                lineToRelative(-7.53f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, 0.32f)
                lineToRelative(-2.6f, 6.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.03f, 0.94f)
                lineToRelative(18f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.34f)
                lineToRelative(-18f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, 0.94f)
                lineToRelative(2.6f, 6.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, 0.32f)
                lineToRelative(7.53f, 1.25f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0f, 0.4f)
                close()
            }
        }.build()
        return _Send24!!
    }

@Suppress("ObjectPropertyName")
private var _Send24: ImageVector? = null
