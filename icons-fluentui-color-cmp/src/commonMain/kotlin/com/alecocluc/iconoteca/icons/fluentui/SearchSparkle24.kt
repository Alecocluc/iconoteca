package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.SearchSparkle24: ImageVector
    get() {
        if (_SearchSparkle24 != null) {
            return _SearchSparkle24!!
        }
        _SearchSparkle24 = ImageVector.Builder(
            name = "SearchSparkle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(13.5f, 5.33f), end = Offset(3f, 17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF29C3FF), start = Offset(3f, 19f), end = Offset(19f, 6f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.84f, 16.37f)
                arcToRelative(8f, 8f, 0f, true, true, 1.43f, -1.4f)
                lineToRelative(4.43f, 4.31f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, 1.44f)
                lineToRelative(-4.46f, -4.35f)
                close()
                moveTo(16f, 10f)
                arcToRelative(6f, 6f, 0f, true, false, -12f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.72f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(7.38f, -10.81f), radius = 28.6137f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(20.78f, 10.21f)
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
                fill = Brush.radialGradient(0.7f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-1.1723f, -22.6578f), radius = 38.6974f, tileMode = TileMode.Clamp),
            ) {
                moveTo(13.09f, 6.41f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, -1.35f, -0.95f)
                lineTo(10.36f, 5f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, 0f, -1.03f)
                lineToRelative(1.38f, -0.44f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, 1.76f, -1.77f)
                lineToRelative(0.01f, -0.03f)
                lineToRelative(0.45f, -1.38f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, 1.03f, 0f)
                lineToRelative(0.44f, 1.38f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, 1.8f, 1.8f)
                lineToRelative(1.38f, 0.44f)
                lineToRelative(0.03f, 0.01f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, 0f, 1.03f)
                lineToRelative(-1.38f, 0.44f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, -1.8f, 1.8f)
                lineToRelative(-0.45f, 1.38f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -1.03f, 0f)
                lineToRelative(-0.44f, -1.38f)
                curveToRelative(-0.1f, -0.3f, -0.25f, -0.6f, -0.45f, -0.85f)
                close()
            }
        }.build()
        return _SearchSparkle24!!
    }

@Suppress("ObjectPropertyName")
private var _SearchSparkle24: ImageVector? = null
