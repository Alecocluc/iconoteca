package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.EarSlash: ImageVector
    get() {
        if (_EarSlash != null) {
            return _EarSlash!!
        }
        _EarSlash = ImageVector.Builder(
            name = "EarSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineTo(191.8f, 210.07f)
                arcToRelative(103.18f, 103.18f, 0f, false, false, 11.83f, -10.77f)
                close()
                moveTo(64.2f, 45.93f)
                lineTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(52.37f, 56.7f)
                arcTo(103.18f, 103.18f, 0f, false, true, 64.2f, 45.93f)
                close()
                moveTo(203.63f, 199.3f)
                lineTo(64.2f, 45.93f)
                arcTo(103.94f, 103.94f, 0f, false, true, 203.63f, 199.3f)
                close()
                moveTo(159f, 104f)
                arcToRelative(32f, 32f, 0f, false, false, -20.08f, -22.09f)
                arcToRelative(8f, 8f, 0f, false, false, -5.45f, 15f)
                arcToRelative(16f, 16f, 0f, false, true, 10f, 11f)
                arcToRelative(8f, 8f, 0f, false, false, 7.74f, 6f)
                arcToRelative(7.68f, 7.68f, 0f, false, false, 2f, -0.26f)
                arcTo(8f, 8f, 0f, false, false, 159f, 104f)
                close()
                moveToRelative(33f, 8f)
                arcToRelative(64f, 64f, 0f, false, false, -85.89f, -60.16f)
                arcToRelative(8f, 8f, 0f, false, false, 5.47f, 15f)
                arcTo(48f, 48f, 0f, false, true, 176f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
                moveToRelative(-44f, 56f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                arcToRelative(24.11f, 24.11f, 0f, false, true, 1f, -7f)
                lineToRelative(-20.45f, -22.5f)
                arcTo(7.91f, 7.91f, 0f, false, true, 104f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                arcToRelative(32f, 32f, 0f, false, true, 0.68f, -6.56f)
                lineTo(84.39f, 91.92f)
                arcTo(47.59f, 47.59f, 0f, false, false, 80f, 112f)
                curveToRelative(0f, 11.9f, 6.71f, 20.5f, 13.82f, 29.6f)
                curveToRelative(7f, 8.92f, 14.18f, 18.15f, 14.18f, 30.4f)
                arcToRelative(20f, 20f, 0f, false, false, 34f, 14.29f)
                arcToRelative(8f, 8f, 0f, true, true, 11.19f, 11.42f)
                arcTo(36f, 36f, 0f, false, true, 92f, 172f)
                curveToRelative(0f, -6.74f, -5f, -13.14f, -10.79f, -20.55f)
                curveTo(73.54f, 141.63f, 64f, 129.41f, 64f, 112f)
                arcToRelative(63.5f, 63.5f, 0f, false, true, 9f, -32.66f)
                lineTo(52.37f, 56.7f)
                arcTo(103.94f, 103.94f, 0f, false, false, 191.8f, 210.07f)
                lineTo(153f, 167.37f)
                arcTo(19.82f, 19.82f, 0f, false, true, 148f, 168f)
                close()
            }
        }.build()
        return _EarSlash!!
    }

@Suppress("ObjectPropertyName")
private var _EarSlash: ImageVector? = null
