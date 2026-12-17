package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Boat: ImageVector
    get() {
        if (_Boat != null) {
            return _Boat!!
        }
        _Boat = ImageVector.Builder(
            name = "Boat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 125.82f)
                verticalLineTo(160.1f)
                curveToRelative(-14.57f, 51.07f, -82.23f, 68.91f, -94.19f, 71.69f)
                arcToRelative(7.91f, 7.91f, 0f, false, true, -3.62f, 0f)
                curveTo(114.23f, 229f, 46.57f, 211.17f, 32f, 160.1f)
                verticalLineTo(125.82f)
                arcToRelative(8f, 8f, 0f, false, true, 5.47f, -7.6f)
                lineTo(128f, 88f)
                lineToRelative(90.53f, 30.22f)
                arcTo(8f, 8f, 0f, false, true, 224f, 125.82f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.06f, 110.63f)
                lineTo(208f, 106.27f)
                verticalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(40f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 56f)
                verticalLineToRelative(50.27f)
                lineToRelative(-13.06f, 4.36f)
                arcTo(16f, 16f, 0f, false, false, 24f, 125.82f)
                verticalLineTo(160.1f)
                arcToRelative(7.73f, 7.73f, 0f, false, false, 0.31f, 2.19f)
                curveToRelative(15.72f, 55.09f, 86.12f, 74.06f, 100.07f, 77.3f)
                arcToRelative(16.19f, 16.19f, 0f, false, false, 7.24f, 0f)
                curveToRelative(13.95f, -3.24f, 84.35f, -22.21f, 100.07f, -77.3f)
                arcToRelative(7.73f, 7.73f, 0f, false, false, 0.31f, -2.19f)
                verticalLineTo(125.82f)
                arcTo(16f, 16f, 0f, false, false, 221.06f, 110.63f)
                close()
                moveTo(64f, 56f)
                horizontalLineTo(192f)
                verticalLineToRelative(44.93f)
                lineTo(130.53f, 80.41f)
                arcToRelative(8f, 8f, 0f, false, false, -5.06f, 0f)
                lineTo(64f, 100.93f)
                close()
                moveTo(216f, 158.94f)
                curveToRelative(-5.78f, 19f, -20.55f, 35.17f, -43.95f, 48.12f)
                arcTo(181.7f, 181.7f, 0f, false, true, 128f, 224f)
                arcToRelative(181.7f, 181.7f, 0f, false, true, -44f, -16.94f)
                curveTo(60.56f, 194.11f, 45.78f, 177.93f, 40f, 158.94f)
                verticalLineTo(125.81f)
                lineToRelative(80f, -26.7f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(99.11f)
                lineToRelative(80f, 26.71f)
                close()
            }
        }.build()
        return _Boat!!
    }

@Suppress("ObjectPropertyName")
private var _Boat: ImageVector? = null
