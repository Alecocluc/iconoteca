package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Baseball: ImageVector
    get() {
        if (_Baseball != null) {
            return _Baseball!!
        }
        _Baseball = ImageVector.Builder(
            name = "Baseball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(60.66f, 59.58f)
                arcTo(95.74f, 95.74f, 0f, false, true, 89.33f, 128f)
                arcToRelative(95.74f, 95.74f, 0f, false, true, -28.67f, 68.42f)
                arcToRelative(96f, 96f, 0f, false, true, 0f, -136.84f)
                close()
                moveToRelative(134.68f, 0f)
                arcToRelative(96f, 96f, 0f, false, false, 0f, 136.84f)
                arcToRelative(96f, 96f, 0f, false, false, 0f, -136.84f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(72.09f, 195.91f)
                curveToRelative(0.82f, -1f, 1.64f, -1.93f, 2.42f, -2.91f)
                arcTo(8f, 8f, 0f, true, false, 62f, 183f)
                lineToRelative(-1.34f, 1.62f)
                arcToRelative(87.82f, 87.82f, 0f, false, true, 0f, -113.24f)
                lineTo(62f, 73f)
                arcTo(8f, 8f, 0f, true, false, 74.51f, 63f)
                curveToRelative(-0.78f, -1f, -1.6f, -2f, -2.42f, -2.91f)
                arcToRelative(87.84f, 87.84f, 0f, false, true, 111.82f, 0f)
                curveToRelative(-0.82f, 1f, -1.64f, 1.92f, -2.42f, 2.91f)
                arcTo(8f, 8f, 0f, true, false, 194f, 73f)
                lineToRelative(1.34f, -1.62f)
                arcToRelative(87.82f, 87.82f, 0f, false, true, 0f, 113.24f)
                lineTo(194f, 183f)
                arcToRelative(8f, 8f, 0f, true, false, -12.48f, 10f)
                curveToRelative(0.78f, 1f, 1.6f, 1.95f, 2.42f, 2.91f)
                arcToRelative(87.84f, 87.84f, 0f, false, true, -111.82f, 0f)
                close()
                moveToRelative(23.8f, -50.59f)
                arcToRelative(104.5f, 104.5f, 0f, false, true, -4.48f, 17.35f)
                arcToRelative(8f, 8f, 0f, false, true, -15.09f, -5.34f)
                arcToRelative(87.1f, 87.1f, 0f, false, false, 3.79f, -14.65f)
                arcToRelative(8f, 8f, 0f, true, true, 15.78f, 2.64f)
                close()
                moveToRelative(0f, -34.64f)
                arcToRelative(8f, 8f, 0f, false, true, -6.57f, 9.21f)
                arcTo(8.52f, 8.52f, 0f, false, true, 88f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, -7.88f, -6.68f)
                arcToRelative(87.1f, 87.1f, 0f, false, false, -3.79f, -14.65f)
                arcToRelative(8f, 8f, 0f, false, true, 15.09f, -5.34f)
                arcTo(104.5f, 104.5f, 0f, false, true, 95.89f, 110.68f)
                close()
                moveToRelative(78.91f, 56.86f)
                arcToRelative(8f, 8f, 0f, false, true, -10.21f, -4.87f)
                arcToRelative(104.5f, 104.5f, 0f, false, true, -4.48f, -17.35f)
                arcToRelative(8f, 8f, 0f, true, true, 15.78f, -2.64f)
                arcToRelative(87.1f, 87.1f, 0f, false, false, 3.79f, 14.65f)
                arcTo(8f, 8f, 0f, false, true, 174.8f, 167.54f)
                close()
                moveToRelative(-14.69f, -56.86f)
                arcToRelative(104.5f, 104.5f, 0f, false, true, 4.48f, -17.35f)
                arcToRelative(8f, 8f, 0f, false, true, 15.09f, 5.34f)
                arcToRelative(87.1f, 87.1f, 0f, false, false, -3.79f, 14.65f)
                arcTo(8f, 8f, 0f, false, true, 168f, 120f)
                arcToRelative(8.52f, 8.52f, 0f, false, true, -1.33f, -0.11f)
                arcTo(8f, 8f, 0f, false, true, 160.11f, 110.68f)
                close()
            }
        }.build()
        return _Baseball!!
    }

@Suppress("ObjectPropertyName")
private var _Baseball: ImageVector? = null
