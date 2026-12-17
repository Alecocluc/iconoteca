package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DismissCircle28: ImageVector
    get() {
        if (_DismissCircle28 != null) {
            return _DismissCircle28!!
        }
        _DismissCircle28 = ImageVector.Builder(
            name = "DismissCircle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFCA2134), start = Offset(5.75f, 3.5f), end = Offset(21.5f, 26.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26f, 14f)
                arcToRelative(12f, 12f, 0f, true, false, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(10.02f, 14.4f), end = Offset(14.71f, 19.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.28f, 9.72f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(15.06f, 14f)
                lineToRelative(3.22f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(14f, 15.06f)
                lineToRelative(-3.22f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(12.94f, 14f)
                lineToRelative(-3.22f, -3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineTo(14f, 12.94f)
                lineToRelative(3.22f, -3.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _DismissCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _DismissCircle28: ImageVector? = null
