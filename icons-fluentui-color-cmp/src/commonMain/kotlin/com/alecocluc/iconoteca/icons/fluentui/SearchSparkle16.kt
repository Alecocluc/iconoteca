package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.SearchSparkle16: ImageVector
    get() {
        if (_SearchSparkle16 != null) {
            return _SearchSparkle16!!
        }
        _SearchSparkle16 = ImageVector.Builder(
            name = "SearchSparkle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(8.75f, 3.5f), end = Offset(2f, 11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF29C3FF), start = Offset(1.68f, 12.63f), end = Offset(12.63f, 3.74f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.82f, 10.88f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2.9f, 2.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.9f, -2.9f)
                close()
                moveToRelative(0.68f, -4.38f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.72f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(2.38f, -12.81f), radius = 28.6137f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(15.78f, 8.21f)
                lineToRelative(-0.76f, -0.25f)
                arcToRelative(1.58f, 1.58f, 0f, false, true, -1f, -1f)
                lineToRelative(-0.25f, -0.76f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, -0.57f, 0f)
                lineToRelative(-0.25f, 0.77f)
                arcToRelative(1.58f, 1.58f, 0f, false, true, -0.98f, 1f)
                lineToRelative(-0.77f, 0.24f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0f, 0.57f)
                lineToRelative(0.77f, 0.25f)
                arcToRelative(1.58f, 1.58f, 0f, false, true, 1f, 1f)
                lineToRelative(0.24f, 0.77f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0.58f, 0f)
                lineToRelative(0.24f, -0.77f)
                arcToRelative(1.58f, 1.58f, 0f, false, true, 1f, -1f)
                lineToRelative(0.77f, -0.24f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0f, -0.57f)
                horizontalLineToRelative(-0.02f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.7f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-1.6868f, -17.6277f), radius = 30.098f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10.88f, 0.28f)
                lineToRelative(0.35f, 1.07f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 1.4f, 1.4f)
                lineToRelative(1.07f, 0.35f)
                horizontalLineToRelative(0.02f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, 0.8f)
                lineToRelative(-1.07f, 0.35f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(-0.35f, 1.07f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, -0.8f, 0f)
                lineToRelative(-0.35f, -1.07f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -1.4f, -1.4f)
                lineTo(7.28f, 3.9f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, -0.8f)
                lineToRelative(1.07f, -0.35f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 1.38f, -1.4f)
                lineToRelative(0.35f, -1.07f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0.8f, 0f)
                close()
            }
        }.build()
        return _SearchSparkle16!!
    }

@Suppress("ObjectPropertyName")
private var _SearchSparkle16: ImageVector? = null
