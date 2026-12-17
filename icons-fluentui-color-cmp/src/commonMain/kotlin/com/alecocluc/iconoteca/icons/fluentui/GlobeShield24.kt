package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.GlobeShield24: ImageVector
    get() {
        if (_GlobeShield24 != null) {
            return _GlobeShield24!!
        }
        _GlobeShield24 = ImageVector.Builder(
            name = "GlobeShield24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF2052CB), start = Offset(6.44f, 5.33f), end = Offset(20.89f, 18.67f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF003580), 1f to Color(0x00003580), center = Offset(18.18f, 17.16f), radius = 8.4015f, tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.41f to Color(0xFF1B44B1), 1f to Color(0x001B44B1), center = Offset(18.56f, 17f), radius = 13.1566f, tileMode = TileMode.Clamp),
                fillAlpha = 0.2f,
            ) {
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0.45f to Color(0x003BD5FF), 0.81f to Color(0xFF3BD5FF), center = Offset(18.32f, 17f), radius = 15.1197f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9.12f, 2.42f)
                arcToRelative(9.6f, 9.6f, 0f, false, false, -0.85f, 1.7f)
                arcTo(18.74f, 18.74f, 0f, false, false, 7.22f, 8.5f)
                horizontalLineTo(2.63f)
                curveToRelative(-0.18f, 0.48f, -0.33f, 0.98f, -0.43f, 1.5f)
                horizontalLineToRelative(4.87f)
                arcToRelative(28.81f, 28.81f, 0f, false, false, 0.09f, 5f)
                horizontalLineToRelative(-4.7f)
                curveToRelative(0.16f, 0.52f, 0.37f, 1.02f, 0.6f, 1.5f)
                horizontalLineToRelative(4.3f)
                curveToRelative(0.22f, 1.26f, 0.52f, 2.4f, 0.9f, 3.37f)
                curveToRelative(0.25f, 0.63f, 0.53f, 1.2f, 0.86f, 1.7f)
                arcToRelative(10f, 10f, 0f, false, false, 5.76f, 0f)
                curveToRelative(0.33f, -0.5f, 0.6f, -1.07f, 0.85f, -1.7f)
                curveToRelative(0.39f, -0.97f, 0.69f, -2.11f, 0.9f, -3.37f)
                horizontalLineToRelative(4.3f)
                curveToRelative(0.24f, -0.48f, 0.45f, -0.98f, 0.61f, -1.5f)
                horizontalLineToRelative(-4.7f)
                arcToRelative(28.15f, 28.15f, 0f, false, false, 0.1f, -5f)
                horizontalLineToRelative(4.86f)
                arcToRelative(9.93f, 9.93f, 0f, false, false, -0.43f, -1.5f)
                horizontalLineToRelative(-4.59f)
                arcToRelative(18.74f, 18.74f, 0f, false, false, -1.05f, -4.37f)
                arcToRelative(9.6f, 9.6f, 0f, false, false, -0.85f, -1.7f)
                arcToRelative(10f, 10f, 0f, false, false, -5.76f, 0f)
                close()
                moveToRelative(-0.4f, 6.08f)
                curveToRelative(0.2f, -1.47f, 0.53f, -2.77f, 0.94f, -3.83f)
                curveToRelative(0.36f, -0.92f, 0.77f, -1.61f, 1.2f, -2.06f)
                curveToRelative(0.42f, -0.45f, 0.8f, -0.61f, 1.14f, -0.61f)
                curveToRelative(0.34f, 0f, 0.72f, 0.16f, 1.14f, 0.6f)
                curveToRelative(0.43f, 0.46f, 0.84f, 1.15f, 1.2f, 2.07f)
                curveToRelative(0.4f, 1.06f, 0.73f, 2.36f, 0.93f, 3.83f)
                horizontalLineTo(8.73f)
                close()
                moveTo(12f, 22f)
                curveToRelative(0.34f, 0f, 0.72f, -0.16f, 1.14f, -0.6f)
                curveToRelative(0.43f, -0.46f, 0.84f, -1.15f, 1.2f, -2.07f)
                curveToRelative(0.31f, -0.81f, 0.58f, -1.77f, 0.77f, -2.83f)
                horizontalLineTo(8.9f)
                curveToRelative(0.2f, 1.06f, 0.46f, 2.02f, 0.77f, 2.83f)
                curveToRelative(0.36f, 0.92f, 0.77f, 1.61f, 1.2f, 2.06f)
                curveToRelative(0.42f, 0.45f, 0.8f, 0.61f, 1.14f, 0.61f)
                close()
                moveTo(8.5f, 12f)
                curveToRelative(0f, 1.05f, 0.06f, 2.05f, 0.17f, 3f)
                horizontalLineToRelative(6.66f)
                arcToRelative(26.52f, 26.52f, 0f, false, false, 0.1f, -5f)
                horizontalLineTo(8.57f)
                curveToRelative(-0.05f, 0.65f, -0.07f, 1.31f, -0.07f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF62BE55), 1f to Color(0xFF1E794A), start = Offset(14.88f, 11f), end = Offset(23.94f, 21.82f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22.5f, 13.01f)
                arcToRelative(7.7f, 7.7f, 0f, false, true, -4.11f, -1.87f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.77f, 0f)
                curveToRelative(-0.69f, 0.58f, -2.21f, 1.7f, -4.12f, 1.87f)
                arcToRelative(0.54f, 0.54f, 0f, false, false, -0.5f, 0.52f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 4.23f, 4.1f, 5.72f, 4.87f, 5.97f)
                curveToRelative(0.09f, 0.02f, 0.17f, 0.02f, 0.26f, 0f)
                curveToRelative(0.78f, -0.25f, 4.87f, -1.74f, 4.87f, -5.97f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.27f, -0.22f, -0.5f, -0.5f, -0.52f)
                close()
            }
        }.build()
        return _GlobeShield24!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeShield24: ImageVector? = null
