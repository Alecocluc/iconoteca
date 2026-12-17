package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.SearchSparkle20: ImageVector
    get() {
        if (_SearchSparkle20 != null) {
            return _SearchSparkle20!!
        }
        _SearchSparkle20 = ImageVector.Builder(
            name = "SearchSparkle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(11.25f, 4.83f), end = Offset(3f, 14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 8.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF29C3FF), start = Offset(2.8f, 15.64f), end = Offset(15.64f, 5.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.54f, 13.6f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(3.43f, 3.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3.43f, -3.43f)
                close()
                moveToRelative(0.96f, -5.1f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.72f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(4.38f, -12.81f), radius = 28.6137f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(17.78f, 8.21f)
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
                fill = Brush.radialGradient(0.7f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(0.3124f, -17.6282f), radius = 30.098f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(12.88f, 0.28f)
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
                arcToRelative(2.23f, 2.23f, 0f, false, false, -1.4f, -1.4f)
                lineTo(9.28f, 3.9f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, -0.8f)
                lineToRelative(1.07f, -0.35f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 1.38f, -1.4f)
                lineToRelative(0.35f, -1.07f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0.8f, 0f)
                close()
            }
        }.build()
        return _SearchSparkle20!!
    }

@Suppress("ObjectPropertyName")
private var _SearchSparkle20: ImageVector? = null
