package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PaintBucket: ImageVector
    get() {
        if (_PaintBucket != null) {
            return _PaintBucket!!
        }
        _PaintBucket = ImageVector.Builder(
            name = "PaintBucket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(116.52f, 16f)
                lineTo(20.69f, 111.83f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.63f)
                lineToRelative(84.85f, 84.85f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineTo(224f, 123.48f)
                close()
                moveToRelative(-6.66f, 114.14f)
                arcToRelative(20f, 20f, 0f, true, true, 28.28f, 0f)
                arcTo(20f, 20f, 0f, false, true, 109.86f, 130.14f)
                close()
                moveTo(248f, 204f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                curveToRelative(0f, -20f, 20f, -36f, 20f, -36f)
                reflectiveCurveTo(248f, 184f, 248f, 204f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233f, 161.75f)
                arcToRelative(8f, 8f, 0f, false, false, -10f, 0f)
                curveToRelative(-0.94f, 0.76f, -23f, 18.68f, -23f, 42.25f)
                arcToRelative(28f, 28f, 0f, false, false, 56f, 0f)
                curveTo(256f, 180.43f, 233.94f, 162.51f, 233f, 161.75f)
                close()
                moveTo(228f, 216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                curveToRelative(0f, -10.18f, 7f, -19.53f, 12f, -24.93f)
                curveToRelative(5f, 5.42f, 12f, 14.8f, 12f, 24.93f)
                arcTo(12f, 12f, 0f, false, true, 228f, 216f)
                close()
                moveToRelative(1.66f, -98.17f)
                lineTo(122.17f, 10.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, 0f)
                lineTo(70.25f, 51f)
                lineTo(45.65f, 26.34f)
                arcTo(8f, 8f, 0f, false, false, 34.34f, 37.66f)
                lineToRelative(24.6f, 24.6f)
                lineTo(15f, 106.17f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, 33.94f)
                lineTo(99.89f, 225f)
                arcToRelative(24f, 24f, 0f, false, false, 33.94f, 0f)
                lineToRelative(95.83f, -95.83f)
                arcTo(8f, 8f, 0f, false, false, 229.66f, 117.83f)
                close()
                moveTo(122.51f, 213.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, 0f)
                lineTo(26.34f, 128.8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.31f)
                lineTo(70.25f, 73.57f)
                lineToRelative(29.12f, 29.12f)
                arcToRelative(28f, 28f, 0f, true, false, 11.31f, -11.32f)
                lineTo(81.57f, 62.26f)
                lineToRelative(35f, -34.95f)
                lineToRelative(96.17f, 96.17f)
                close()
                moveToRelative(-7f, -106.14f)
                lineToRelative(0f, 0f)
                arcToRelative(13.26f, 13.26f, 0f, true, true, -0.05f, 0.06f)
                reflectiveCurveTo(115.51f, 107.53f, 115.51f, 107.52f)
                close()
            }
        }.build()
        return _PaintBucket!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBucket: ImageVector? = null
