package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.SearchSparkle48: ImageVector
    get() {
        if (_SearchSparkle48 != null) {
            return _SearchSparkle48!!
        }
        _SearchSparkle48 = ImageVector.Builder(
            name = "SearchSparkle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(28f, 11.67f), end = Offset(7f, 35f), tileMode = TileMode.Clamp),
            ) {
                moveTo(35f, 21f)
                arcToRelative(14f, 14f, 0f, true, true, -28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF29C3FF), start = Offset(7f, 39f), end = Offset(39f, 13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(31.2f, 33.32f)
                arcToRelative(16f, 16f, 0f, true, true, 2.12f, -2.12f)
                lineToRelative(9.24f, 9.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineToRelative(-9.24f, -9.24f)
                close()
                moveTo(34f, 21f)
                arcToRelative(13f, 13f, 0f, true, false, -26f, 0f)
                arcToRelative(13f, 13f, 0f, false, false, 26f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.72f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(18.48f, -18.9f), radius = 51.5503f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(41.23f, 18.54f)
                lineToRelative(1.38f, 0.44f)
                lineToRelative(0.03f, 0.01f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, 0f, 1.03f)
                lineToRelative(-1.38f, 0.44f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, -1.8f, 1.8f)
                lineToRelative(-0.45f, 1.38f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -1.03f, 0.01f)
                lineToRelative(-0.44f, -1.38f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, -1.36f, -1.61f)
                verticalLineToRelative(-0.02f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, -0.44f, -0.18f)
                lineTo(34.36f, 20f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, 0f, -1.03f)
                lineToRelative(1.38f, -0.44f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, 1.77f, -1.8f)
                lineToRelative(0.45f, -1.38f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, 1.03f, 0f)
                lineToRelative(0.44f, 1.38f)
                arcToRelative(2.83f, 2.83f, 0f, false, false, 1.8f, 1.8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.7f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(0.9f, -42.8f), radius = 73.0951f, tileMode = TileMode.Clamp),
            ) {
                moveTo(27.4f, 11.6f)
                arcToRelative(5.36f, 5.36f, 0f, false, true, 1.28f, 2.11f)
                lineToRelative(0.85f, 2.6f)
                arcToRelative(1.03f, 1.03f, 0f, false, false, 1.94f, 0f)
                lineToRelative(0.85f, -2.6f)
                arcToRelative(5.36f, 5.36f, 0f, false, true, 3.4f, -3.39f)
                lineToRelative(2.6f, -0.84f)
                arcToRelative(1.03f, 1.03f, 0f, false, false, 0f, -1.94f)
                lineToRelative(-0.06f, -0.02f)
                lineToRelative(-2.6f, -0.84f)
                arcToRelative(5.36f, 5.36f, 0f, false, true, -3.4f, -3.4f)
                lineToRelative(-0.84f, -2.6f)
                arcToRelative(1.03f, 1.03f, 0f, false, false, -1.94f, 0f)
                lineToRelative(-0.85f, 2.6f)
                lineToRelative(-0.02f, 0.07f)
                arcToRelative(5.36f, 5.36f, 0f, false, true, -3.32f, 3.33f)
                lineToRelative(-2.6f, 0.84f)
                arcToRelative(1.03f, 1.03f, 0f, false, false, 0f, 1.94f)
                lineToRelative(2.6f, 0.85f)
                curveToRelative(0.8f, 0.26f, 1.51f, 0.7f, 2.1f, 1.3f)
                close()
            }
        }.build()
        return _SearchSparkle48!!
    }

@Suppress("ObjectPropertyName")
private var _SearchSparkle48: ImageVector? = null
