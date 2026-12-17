package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DismissCircle16: ImageVector
    get() {
        if (_DismissCircle16 != null) {
            return _DismissCircle16!!
        }
        _DismissCircle16 = ImageVector.Builder(
            name = "DismissCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFCA2134), start = Offset(3.88f, 2.75f), end = Offset(13f, 16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcTo(6f, 6f, 0f, false, true, 8f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(6.01f, 8.2f), end = Offset(8.35f, 10.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.9f, 5.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                lineTo(8f, 7.3f)
                lineToRelative(1.4f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.18f, 0.17f, 0.2f, 0.44f, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                lineTo(8.7f, 8f)
                lineToRelative(1.4f, 1.4f)
                curveToRelative(0.18f, 0.17f, 0.2f, 0.44f, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.06f)
                lineToRelative(-0.07f, -0.06f)
                lineTo(8f, 8.7f)
                lineToRelative(-1.4f, 1.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.06f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.63f)
                lineToRelative(0.06f, -0.07f)
                lineTo(7.3f, 8f)
                lineTo(5.9f, 6.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.63f)
                lineToRelative(0.06f, -0.07f)
                close()
            }
        }.build()
        return _DismissCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _DismissCircle16: ImageVector? = null
