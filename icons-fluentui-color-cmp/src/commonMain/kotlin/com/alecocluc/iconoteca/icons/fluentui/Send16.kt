package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Send16: ImageVector
    get() {
        if (_Send16 != null) {
            return _Send16!!
        }
        _Send16 = ImageVector.Builder(
            name = "Send16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2052CB), center = Offset(0.5f, 8f), radius = 7.4381f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8.8f, 8.96f)
                lineTo(2f, 11f)
                lineToRelative(0.89f, -3f)
                lineToRelative(-0.9f, -3f)
                lineTo(8.8f, 7.04f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.92f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3BD5FF), 1f to Color(0xFF0094F0), start = Offset(1f, -4.69f), end = Offset(12.99f, 11.24f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1.72f, 1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, 0.55f)
                lineToRelative(1.4f, 4.85f)
                curveToRelative(0.06f, 0.18f, 0.21f, 0.32f, 0.4f, 0.35f)
                lineToRelative(5.69f, 0.95f)
                curveToRelative(0.27f, 0.06f, 0.27f, 0.44f, 0f, 0.5f)
                lineToRelative(-5.69f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.35f)
                lineToRelative(-1.4f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, 0.55f)
                lineToRelative(13f, -6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.9f)
                lineToRelative(-13f, -6.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0x00DCF8FF), 0.77f to Color(0xB2FF6CE8), start = Offset(8f, 4.77f), end = Offset(11.64f, 14.62f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1.72f, 1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, 0.55f)
                lineToRelative(1.4f, 4.85f)
                curveToRelative(0.06f, 0.18f, 0.21f, 0.32f, 0.4f, 0.35f)
                lineToRelative(5.69f, 0.95f)
                curveToRelative(0.27f, 0.06f, 0.27f, 0.44f, 0f, 0.5f)
                lineToRelative(-5.69f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.35f)
                lineToRelative(-1.4f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, 0.55f)
                lineToRelative(13f, -6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.9f)
                lineToRelative(-13f, -6.5f)
                close()
            }
        }.build()
        return _Send16!!
    }

@Suppress("ObjectPropertyName")
private var _Send16: ImageVector? = null
