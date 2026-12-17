package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonAvailable24: ImageVector
    get() {
        if (_PersonAvailable24 != null) {
            return _PersonAvailable24!!
        }
        _PersonAvailable24 = ImageVector.Builder(
            name = "PersonAvailable24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(5.81f, 15.06f), end = Offset(8.39f, 23.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.75f, 14f)
                curveTo(17f, 14f, 18f, 15f, 18f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.5f, 1.6f)
                curveTo(15.93f, 20.93f, 13.41f, 22f, 10f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15f, 3f, 14f, 4.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(10f, 13.05f), end = Offset(13.62f, 26.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.75f, 14f)
                curveTo(17f, 14f, 18f, 15f, 18f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.5f, 1.6f)
                curveTo(15.93f, 20.93f, 13.41f, 22f, 10f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15f, 3f, 14f, 4.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.49f to Color(0xFF30116E), 0.91f to Color(0x0030116E), center = Offset(17.5f, 18.5f), radius = 8.5f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(15.75f, 14f)
                curveTo(17f, 14f, 18f, 15f, 18f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.5f, 1.6f)
                curveTo(15.93f, 20.93f, 13.41f, 22f, 10f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15f, 3f, 14f, 4.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(7.38f, 3.33f), end = Offset(12.47f, 11.47f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(12.39f, 14.06f), end = Offset(19.98f, 21.95f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(15.31f, 15.51f), end = Offset(16.45f, 21.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.85f, 15.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.65f, 1.64f)
                lineToRelative(3.65f, -3.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _PersonAvailable24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAvailable24: ImageVector? = null
