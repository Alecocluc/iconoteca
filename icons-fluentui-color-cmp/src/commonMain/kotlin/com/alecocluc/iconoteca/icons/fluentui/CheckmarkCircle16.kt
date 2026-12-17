package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CheckmarkCircle16: ImageVector
    get() {
        if (_CheckmarkCircle16 != null) {
            return _CheckmarkCircle16!!
        }
        _CheckmarkCircle16 = ImageVector.Builder(
            name = "CheckmarkCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(2.43f, 4.25f), end = Offset(10.71f, 12.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(6.12f, 6.45f), end = Offset(7.08f, 11.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.12f, 6.16f)
                lineTo(7.25f, 9.04f)
                lineToRelative(-1.4f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.71f)
                lineTo(6.9f, 10.1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3.23f, -3.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, -0.7f)
                close()
            }
        }.build()
        return _CheckmarkCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircle16: ImageVector? = null
