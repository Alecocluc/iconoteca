package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DismissCircle48: ImageVector
    get() {
        if (_DismissCircle48 != null) {
            return _DismissCircle48!!
        }
        _DismissCircle48 = ImageVector.Builder(
            name = "DismissCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFCA2134), start = Offset(10.25f, 6.5f), end = Offset(36.5f, 45.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(16.71f, 24.73f), end = Offset(25.3f, 33.66f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(17.78f, 16.02f)
                lineToRelative(0.1f, 0.1f)
                lineTo(24f, 22.23f)
                lineToRelative(6.12f, -6.11f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.66f, -0.1f)
                lineToRelative(0.1f, 0.1f)
                curveToRelative(0.46f, 0.45f, 0.49f, 1.17f, 0.1f, 1.66f)
                lineToRelative(-0.1f, 0.1f)
                lineTo(25.77f, 24f)
                lineToRelative(6.11f, 6.12f)
                curveToRelative(0.46f, 0.45f, 0.49f, 1.17f, 0.1f, 1.66f)
                lineToRelative(-0.1f, 0.1f)
                curveToRelative(-0.45f, 0.46f, -1.17f, 0.49f, -1.66f, 0.1f)
                lineToRelative(-0.1f, -0.1f)
                lineTo(24f, 25.77f)
                lineToRelative(-6.12f, 6.11f)
                curveToRelative(-0.45f, 0.46f, -1.17f, 0.49f, -1.66f, 0.1f)
                lineToRelative(-0.1f, -0.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.1f, -1.66f)
                lineToRelative(0.1f, -0.1f)
                lineTo(22.23f, 24f)
                lineToRelative(-6.11f, -6.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.1f, -1.66f)
                lineToRelative(0.1f, -0.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.66f, -0.1f)
                close()
            }
        }.build()
        return _DismissCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _DismissCircle48: ImageVector? = null
