package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.FastForwardCircle24: ImageVector
    get() {
        if (_FastForwardCircle24 != null) {
            return _FastForwardCircle24!!
        }
        _FastForwardCircle24 = ImageVector.Builder(
            name = "FastForwardCircle24",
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
                fill = SolidColor(Color(0xFF212121)),
            ) {
                moveTo(12.53f, 8.88f)
                curveToRelative(0f, -0.71f, 0.85f, -1.13f, 1.46f, -0.72f)
                lineToRelative(4.62f, 3.12f)
                arcToRelative(0.86f, 0.86f, 0f, false, true, 0f, 1.44f)
                lineToRelative(-4.62f, 3.12f)
                curveToRelative(-0.61f, 0.4f, -1.46f, 0f, -1.46f, -0.72f)
                verticalLineToRelative(-2.03f)
                lineToRelative(-4.08f, 2.75f)
                curveToRelative(-0.6f, 0.4f, -1.45f, 0f, -1.45f, -0.72f)
                verticalLineTo(8.88f)
                curveToRelative(0f, -0.71f, 0.84f, -1.13f, 1.45f, -0.72f)
                lineToRelative(4.08f, 2.75f)
                verticalLineTo(8.88f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(9.25f, 8.82f), end = Offset(10.96f, 17.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.53f, 8.88f)
                curveToRelative(0f, -0.71f, 0.85f, -1.13f, 1.46f, -0.72f)
                lineToRelative(4.62f, 3.12f)
                arcToRelative(0.86f, 0.86f, 0f, false, true, 0f, 1.44f)
                lineToRelative(-4.62f, 3.12f)
                curveToRelative(-0.61f, 0.4f, -1.46f, 0f, -1.46f, -0.72f)
                verticalLineToRelative(-2.03f)
                lineToRelative(-4.08f, 2.75f)
                curveToRelative(-0.6f, 0.4f, -1.45f, 0f, -1.45f, -0.72f)
                verticalLineTo(8.88f)
                curveToRelative(0f, -0.71f, 0.84f, -1.13f, 1.45f, -0.72f)
                lineToRelative(4.08f, 2.75f)
                verticalLineTo(8.88f)
                close()
            }
        }.build()
        return _FastForwardCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _FastForwardCircle24: ImageVector? = null
