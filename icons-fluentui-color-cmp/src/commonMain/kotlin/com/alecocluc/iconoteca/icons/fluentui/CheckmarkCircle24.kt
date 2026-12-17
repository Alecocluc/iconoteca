package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CheckmarkCircle24: ImageVector
    get() {
        if (_CheckmarkCircle24 != null) {
            return _CheckmarkCircle24!!
        }
        _CheckmarkCircle24 = ImageVector.Builder(
            name = "CheckmarkCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(2.71f, 5.75f), end = Offset(16.52f, 20.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(9.19f, 9.41f), end = Offset(10.68f, 16.71f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(15.22f, 8.97f)
                lineToRelative(-4.47f, 4.47f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                close()
            }
        }.build()
        return _CheckmarkCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircle24: ImageVector? = null
