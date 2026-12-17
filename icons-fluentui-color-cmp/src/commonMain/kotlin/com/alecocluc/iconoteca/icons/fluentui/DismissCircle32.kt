package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DismissCircle32: ImageVector
    get() {
        if (_DismissCircle32 != null) {
            return _DismissCircle32!!
        }
        _DismissCircle32 = ImageVector.Builder(
            name = "DismissCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFCA2134), start = Offset(6.38f, 3.75f), end = Offset(24.75f, 30.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(10.7f, 16.53f), end = Offset(16.95f, 23.03f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21.7f, 10.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(17.42f, 16f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineTo(16f, 17.42f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineTo(14.58f, 16f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.4f)
                lineTo(16f, 14.58f)
                lineToRelative(4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
        }.build()
        return _DismissCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _DismissCircle32: ImageVector? = null
