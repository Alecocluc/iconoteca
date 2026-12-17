package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Camera20: ImageVector
    get() {
        if (_Camera20 != null) {
            return _Camera20!!
        }
        _Camera20 = ImageVector.Builder(
            name = "Camera20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.54f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(-0.4999f, 3.0068f), radius = 23.7539f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.78f, 2.83f)
                curveToRelative(0.25f, -0.51f, 0.77f, -0.83f, 1.34f, -0.83f)
                horizontalLineToRelative(3.76f)
                curveToRelative(0.57f, 0f, 1.1f, 0.32f, 1.35f, 0.83f)
                lineTo(13.8f, 4f)
                horizontalLineToRelative(1.69f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(1.69f)
                lineToRelative(0.59f, -1.17f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF312A9A), 1f to Color(0x00312A9A), center = Offset(12f, 11.23f), radius = 5.7909f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(6.78f, 2.83f)
                curveToRelative(0.25f, -0.51f, 0.77f, -0.83f, 1.34f, -0.83f)
                horizontalLineToRelative(3.76f)
                curveToRelative(0.57f, 0f, 1.1f, 0.32f, 1.35f, 0.83f)
                lineTo(13.8f, 4f)
                horizontalLineToRelative(1.69f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(1.69f)
                lineToRelative(0.59f, -1.17f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFDECBFF), start = Offset(7.5f, 6f), end = Offset(11.5f, 15.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 10f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.24f to Color(0xFF3BD5FF), 1f to Color(0xFF2052CB), center = Offset(6f, 5.5f), radius = 8.5147f, tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 10f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF08AF4), 1f to Color(0xFFF462AB), start = Offset(14f, 6.5f), end = Offset(16f, 8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Camera20!!
    }

@Suppress("ObjectPropertyName")
private var _Camera20: ImageVector? = null
