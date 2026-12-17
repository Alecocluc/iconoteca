package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ShieldCheckmark16: ImageVector
    get() {
        if (_ShieldCheckmark16 != null) {
            return _ShieldCheckmark16!!
        }
        _ShieldCheckmark16 = ImageVector.Builder(
            name = "ShieldCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF0FAFFF), 0.53f to Color(0xFF367AF2), 0.68f to Color(0xFF5750E2), 0.86f to Color(0xFFCC23D1), center = Offset(-0.9306f, -4.7498f), radius = 27.864f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7.65f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                arcTo(5.71f, 5.71f, 0f, false, false, 12.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 3.22f, -1.64f, 5.4f, -4.84f, 6.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0f)
                curveTo(4.64f, 12.91f, 3f, 10.72f, 3f, 7.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(1.53f, 0f, 2.9f, -0.61f, 4.15f, -1.85f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0xFF1E1868), 1f to Color(0x001E1868), center = Offset(10f, 12f), radius = 6f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(7.65f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                arcTo(5.71f, 5.71f, 0f, false, false, 12.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 3.22f, -1.64f, 5.4f, -4.84f, 6.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0f)
                curveTo(4.64f, 12.91f, 3f, 10.72f, 3f, 7.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(1.53f, 0f, 2.9f, -0.61f, 4.15f, -1.85f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(6.32f, 7.69f), end = Offset(12.53f, 14.14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(8.94f, 8.91f), end = Offset(9.95f, 13.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.85f, 8.65f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(2.65f, -2.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _ShieldCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheckmark16: ImageVector? = null
