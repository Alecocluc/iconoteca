package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.GlobeShield48: ImageVector
    get() {
        if (_GlobeShield48 != null) {
            return _GlobeShield48!!
        }
        _GlobeShield48 = ImageVector.Builder(
            name = "GlobeShield48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF2052CB), start = Offset(12.89f, 10.67f), end = Offset(41.78f, 37.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF003580), 1f to Color(0x00003580), center = Offset(36.34f, 34.32f), radius = 16.8029f, tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.41f to Color(0xFF1B44B1), 1f to Color(0x001B44B1), center = Offset(37.13f, 34f), radius = 26.3132f, tileMode = TileMode.Clamp),
                fillAlpha = 0.2f,
            ) {
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0.45f to Color(0x003BD5FF), 0.81f to Color(0xFF3BD5FF), center = Offset(37.5f, 37f), radius = 27.0932f, tileMode = TileMode.Clamp),
            ) {
                moveTo(18.91f, 4.65f)
                curveToRelative(-0.8f, 1.07f, -1.5f, 2.37f, -2.12f, 3.84f)
                arcTo(34.56f, 34.56f, 0f, false, false, 14.67f, 16f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.36f, 0.8f, -0.66f, 1.64f, -0.9f, 2.5f)
                horizontalLineToRelative(9.54f)
                arcToRelative(48.5f, 48.5f, 0f, false, false, 0.06f, 11.5f)
                horizontalLineTo(4.92f)
                curveToRelative(0.27f, 0.86f, 0.6f, 1.7f, 0.97f, 2.5f)
                horizontalLineToRelative(8.87f)
                curveToRelative(0.48f, 2.62f, 1.18f, 5f, 2.03f, 7.01f)
                arcToRelative(18.66f, 18.66f, 0f, false, false, 2.12f, 3.84f)
                arcToRelative(20.03f, 20.03f, 0f, false, false, 10.18f, 0f)
                curveToRelative(0.8f, -1.07f, 1.5f, -2.37f, 2.12f, -3.84f)
                arcToRelative(34.04f, 34.04f, 0f, false, false, 2.03f, -7.01f)
                horizontalLineToRelative(8.87f)
                curveToRelative(0.38f, -0.8f, 0.7f, -1.64f, 0.97f, -2.5f)
                horizontalLineToRelative(-9.45f)
                arcToRelative(48.31f, 48.31f, 0f, false, false, 0.06f, -11.5f)
                horizontalLineToRelative(9.54f)
                curveToRelative(-0.24f, -0.86f, -0.54f, -1.7f, -0.9f, -2.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(34.55f, 34.55f, 0f, false, false, -2.12f, -7.51f)
                arcToRelative(18.66f, 18.66f, 0f, false, false, -2.12f, -3.84f)
                arcToRelative(20.03f, 20.03f, 0f, false, false, -10.18f, 0f)
                close()
                moveTo(17.21f, 16f)
                curveToRelative(0.45f, -2.48f, 1.1f, -4.7f, 1.88f, -6.54f)
                arcToRelative(13.91f, 13.91f, 0f, false, true, 2.55f, -4.17f)
                curveTo(22.54f, 4.35f, 23.34f, 4f, 24f, 4f)
                curveToRelative(0.66f, 0f, 1.47f, 0.35f, 2.36f, 1.29f)
                curveToRelative(0.9f, 0.93f, 1.78f, 2.33f, 2.55f, 4.17f)
                arcTo(31.61f, 31.61f, 0f, false, true, 30.8f, 16f)
                horizontalLineTo(17.21f)
                close()
                moveTo(24f, 44f)
                curveToRelative(0.66f, 0f, 1.47f, -0.35f, 2.36f, -1.29f)
                curveToRelative(0.9f, -0.93f, 1.78f, -2.33f, 2.55f, -4.17f)
                arcToRelative(31.06f, 31.06f, 0f, false, false, 1.79f, -6.04f)
                horizontalLineTo(17.3f)
                arcToRelative(31.07f, 31.07f, 0f, false, false, 1.79f, 6.04f)
                arcToRelative(13.91f, 13.91f, 0f, false, false, 2.55f, 4.17f)
                curveToRelative(0.9f, 0.94f, 1.7f, 1.29f, 2.36f, 1.29f)
                close()
                moveToRelative(-7.5f, -20f)
                curveToRelative(0f, 2.1f, 0.14f, 4.1f, 0.39f, 6f)
                horizontalLineToRelative(14.22f)
                arcToRelative(45.68f, 45.68f, 0f, false, false, 0.06f, -11.5f)
                horizontalLineTo(16.83f)
                arcToRelative(45.88f, 45.88f, 0f, false, false, -0.33f, 5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF62BE55), 1f to Color(0xFF1E794A), start = Offset(29.75f, 24f), end = Offset(46.03f, 45.23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(28f, 40.46f)
                arcToRelative(11.44f, 11.44f, 0f, false, true, -2f, -6.56f)
                verticalLineToRelative(-5.78f)
                curveToRelative(0f, -0.45f, 0.37f, -0.82f, 0.83f, -0.82f)
                curveToRelative(1.56f, 0f, 3.1f, -0.29f, 4.6f, -0.86f)
                arcToRelative(15.75f, 15.75f, 0f, false, false, 4.07f, -2.28f)
                curveToRelative(0.3f, -0.21f, 0.7f, -0.21f, 1f, 0f)
                curveToRelative(0.76f, 0.57f, 1.51f, 1.05f, 2.28f, 1.46f)
                curveToRelative(0.92f, 0.5f, 1.84f, 0.88f, 2.78f, 1.15f)
                arcToRelative(12.84f, 12.84f, 0f, false, false, 3.6f, 0.53f)
                curveToRelative(0.47f, 0f, 0.84f, 0.37f, 0.84f, 0.82f)
                verticalLineToRelative(5.78f)
                curveToRelative(0f, 5.5f, -3.29f, 9.54f, -9.7f, 12.04f)
                arcToRelative(0.84f, 0.84f, 0f, false, true, -0.6f, 0f)
                arcToRelative(19.84f, 19.84f, 0f, false, true, -5.96f, -3.52f)
                arcTo(12.85f, 12.85f, 0f, false, true, 28f, 40.46f)
                close()
            }
        }.build()
        return _GlobeShield48!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeShield48: ImageVector? = null
