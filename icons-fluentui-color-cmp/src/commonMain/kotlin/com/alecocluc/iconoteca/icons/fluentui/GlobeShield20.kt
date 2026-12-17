package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.GlobeShield20: ImageVector
    get() {
        if (_GlobeShield20 != null) {
            return _GlobeShield20!!
        }
        _GlobeShield20 = ImageVector.Builder(
            name = "GlobeShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF2052CB), start = Offset(5.56f, 4.67f), end = Offset(17.11f, 15.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF003580), 1f to Color(0x00003580), center = Offset(14.94f, 14.12f), radius = 6.7212f, tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.41f to Color(0xFF1B44B1), 1f to Color(0x001B44B1), center = Offset(15.25f, 14f), radius = 10.5253f, tileMode = TileMode.Clamp),
                fillAlpha = 0.2f,
            ) {
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0.45f to Color(0x003BD5FF), 0.81f to Color(0xFF3BD5FF), center = Offset(15f, 14f), radius = 12.0242f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7.85f, 2.3f)
                curveToRelative(-0.3f, 0.42f, -0.58f, 0.93f, -0.81f, 1.5f)
                curveToRelative(-0.37f, 0.9f, -0.65f, 2f, -0.83f, 3.2f)
                horizontalLineTo(2.58f)
                curveToRelative(-0.13f, 0.32f, -0.24f, 0.66f, -0.33f, 1f)
                horizontalLineTo(6.1f)
                arcToRelative(21.55f, 21.55f, 0f, false, false, 0f, 4f)
                horizontalLineTo(2.25f)
                curveToRelative(0.09f, 0.34f, 0.2f, 0.68f, 0.33f, 1f)
                horizontalLineToRelative(3.63f)
                curveToRelative(0.18f, 1.2f, 0.46f, 2.3f, 0.83f, 3.2f)
                curveToRelative(0.23f, 0.57f, 0.5f, 1.08f, 0.81f, 1.5f)
                arcToRelative(8f, 8f, 0f, false, false, 4.3f, 0f)
                curveToRelative(0.3f, -0.42f, 0.58f, -0.93f, 0.81f, -1.5f)
                curveToRelative(0.37f, -0.9f, 0.65f, -2f, 0.83f, -3.2f)
                horizontalLineToRelative(3.63f)
                curveToRelative(0.13f, -0.32f, 0.24f, -0.66f, 0.33f, -1f)
                horizontalLineTo(13.9f)
                arcToRelative(21.54f, 21.54f, 0f, false, false, 0f, -4f)
                horizontalLineToRelative(3.84f)
                curveToRelative(-0.09f, -0.34f, -0.2f, -0.68f, -0.33f, -1f)
                horizontalLineToRelative(-3.63f)
                curveToRelative(-0.18f, -1.2f, -0.46f, -2.3f, -0.83f, -3.2f)
                arcToRelative(7.06f, 7.06f, 0f, false, false, -0.81f, -1.5f)
                arcToRelative(8f, 8f, 0f, false, false, -4.3f, 0f)
                close()
                moveTo(7.22f, 7f)
                curveToRelative(0.17f, -1.08f, 0.42f, -2.04f, 0.74f, -2.82f)
                curveToRelative(0.3f, -0.73f, 0.65f, -1.3f, 1f, -1.66f)
                curveTo(9.33f, 2.15f, 9.68f, 2f, 10f, 2f)
                curveToRelative(0.33f, 0f, 0.68f, 0.15f, 1.03f, 0.52f)
                curveToRelative(0.36f, 0.37f, 0.7f, 0.93f, 1f, 1.66f)
                curveToRelative(0.33f, 0.78f, 0.58f, 1.74f, 0.75f, 2.82f)
                horizontalLineTo(7.22f)
                close()
                moveTo(10f, 18f)
                curveToRelative(0.33f, 0f, 0.68f, -0.15f, 1.03f, -0.52f)
                curveToRelative(0.36f, -0.37f, 0.7f, -0.93f, 1f, -1.66f)
                curveToRelative(0.33f, -0.78f, 0.58f, -1.74f, 0.75f, -2.82f)
                horizontalLineTo(7.22f)
                curveToRelative(0.17f, 1.08f, 0.42f, 2.04f, 0.74f, 2.82f)
                curveToRelative(0.3f, 0.73f, 0.65f, 1.3f, 1f, 1.66f)
                curveToRelative(0.36f, 0.37f, 0.71f, 0.52f, 1.04f, 0.52f)
                close()
                moveToRelative(-3f, -8f)
                curveToRelative(0f, 0.7f, 0.03f, 1.36f, 0.1f, 2f)
                horizontalLineToRelative(5.8f)
                arcToRelative(20.47f, 20.47f, 0f, false, false, 0f, -4f)
                horizontalLineTo(7.1f)
                curveToRelative(-0.07f, 0.64f, -0.1f, 1.3f, -0.1f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF62BE55), 1f to Color(0xFF1E794A), start = Offset(12.5f, 9f), end = Offset(20.02f, 17.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 18.52f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, -3f, -4.58f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.54f)
                arcToRelative(5.7f, 5.7f, 0f, false, false, 3.06f, -1.72f)
                arcTo(0.6f, 0.6f, 0f, false, true, 15f, 9f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.44f, 0.18f)
                arcToRelative(5.7f, 5.7f, 0f, false, false, 3.06f, 1.72f)
                curveToRelative(0.27f, 0.04f, 0.5f, 0.26f, 0.5f, 0.54f)
                verticalLineTo(14f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, -3f, 4.52f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -1f, 0.4f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -1f, -0.4f)
                close()
            }
        }.build()
        return _GlobeShield20!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeShield20: ImageVector? = null
