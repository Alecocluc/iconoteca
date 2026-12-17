package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Send28: ImageVector
    get() {
        if (_Send28 != null) {
            return _Send28!!
        }
        _Send28 = ImageVector.Builder(
            name = "Send28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2052CB), center = Offset(0.39f, 14f), radius = 9.61f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(4.7f, 14f)
                lineToRelative(-0.8f, 3f)
                lineToRelative(10.82f, -2.01f)
                curveToRelative(1.09f, -0.2f, 1.09f, -1.77f, 0f, -1.97f)
                lineTo(3.9f, 11f)
                lineToRelative(0.8f, 3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3BD5FF), 1f to Color(0xFF0094F0), start = Offset(2f, -6.85f), end = Offset(21.46f, 20.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.79f, 2.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.75f, 1.46f)
                lineToRelative(2.02f, 7.53f)
                arcToRelative(1f, 1f, 0f, false, false, 0.82f, 0.73f)
                lineToRelative(9.89f, 1.41f)
                curveToRelative(0.28f, 0.04f, 0.28f, 0.46f, 0f, 0.5f)
                lineToRelative(-9.88f, 1.4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.83f, 0.74f)
                lineToRelative(-2.02f, 7.54f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.75f, 1.45f)
                lineToRelative(21.5f, -10.25f)
                curveToRelative(0.95f, -0.45f, 0.95f, -1.8f, 0f, -2.26f)
                lineTo(3.79f, 2.62f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0x00DCF8FF), 0.77f to Color(0xB2FF6CE8), start = Offset(14f, 8.7f), end = Offset(19.79f, 25.05f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.79f, 2.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.75f, 1.46f)
                lineToRelative(2.02f, 7.53f)
                arcToRelative(1f, 1f, 0f, false, false, 0.82f, 0.73f)
                lineToRelative(9.89f, 1.41f)
                curveToRelative(0.28f, 0.04f, 0.28f, 0.46f, 0f, 0.5f)
                lineToRelative(-9.88f, 1.4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.83f, 0.74f)
                lineToRelative(-2.02f, 7.54f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.75f, 1.45f)
                lineToRelative(21.5f, -10.25f)
                curveToRelative(0.95f, -0.45f, 0.95f, -1.8f, 0f, -2.26f)
                lineTo(3.79f, 2.62f)
                close()
            }
        }.build()
        return _Send28!!
    }

@Suppress("ObjectPropertyName")
private var _Send28: ImageVector? = null
