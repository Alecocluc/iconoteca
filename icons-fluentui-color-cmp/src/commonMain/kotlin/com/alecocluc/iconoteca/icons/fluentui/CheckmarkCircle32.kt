package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CheckmarkCircle32: ImageVector
    get() {
        if (_CheckmarkCircle32 != null) {
            return _CheckmarkCircle32!!
        }
        _CheckmarkCircle32 = ImageVector.Builder(
            name = "CheckmarkCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(3f, 7.25f), end = Offset(22.32f, 27.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(30f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, -28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(12.03f, 11.97f), end = Offset(14.16f, 22.66f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22.7f, 12.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-6.8f, 6.79f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(7.5f, -7.5f)
                close()
            }
        }.build()
        return _CheckmarkCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircle32: ImageVector? = null
