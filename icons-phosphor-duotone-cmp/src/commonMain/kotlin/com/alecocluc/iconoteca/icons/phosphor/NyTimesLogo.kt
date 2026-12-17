package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NyTimesLogo: ImageVector
    get() {
        if (_NyTimesLogo != null) {
            return _NyTimesLogo!!
        }
        _NyTimesLogo = ImageVector.Builder(
            name = "NyTimesLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 112f)
                verticalLineTo(224f)
                arcToRelative(79.58f, 79.58f, 0f, false, true, -32f, -6.66f)
                verticalLineTo(129.07f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 136f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 136f)
                close()
                moveToRelative(12.62f, -32.75f)
                lineTo(118.91f, 72.59f)
                arcTo(71.95f, 71.95f, 0f, false, false, 56.06f, 141.3f)
                lineToRelative(68.18f, -36.36f)
                arcTo(8f, 8f, 0f, false, true, 136f, 112f)
                verticalLineTo(215.55f)
                arcToRelative(71.64f, 71.64f, 0f, false, false, 60.71f, -50f)
                arcTo(8f, 8f, 0f, false, true, 212f, 170.4f)
                arcTo(88f, 88f, 0f, true, true, 51.74f, 100.1f)
                arcTo(36f, 36f, 0f, false, true, 68f, 32f)
                arcToRelative(8.05f, 8.05f, 0f, false, true, 3.38f, 0.75f)
                lineTo(189.63f, 87.93f)
                arcTo(20f, 20f, 0f, false, false, 188f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                arcTo(8.05f, 8.05f, 0f, false, true, 184.62f, 103.25f)
                close()
                moveTo(88f, 203.83f)
                verticalLineTo(142.4f)
                lineTo(57.51f, 158.66f)
                arcTo(72.15f, 72.15f, 0f, false, false, 88f, 203.83f)
                close()
                moveToRelative(32f, -78.5f)
                lineToRelative(-16f, 8.54f)
                verticalLineToRelative(78f)
                arcToRelative(71f, 71f, 0f, false, false, 16f, 3.67f)
                close()
                moveTo(96.13f, 62f)
                lineTo(66.37f, 48.07f)
                arcToRelative(20f, 20f, 0f, false, false, -5.2f, 38.71f)
                curveToRelative(0.6f, -0.71f, 1.2f, -1.42f, 1.84f, -2.11f)
                arcTo(88f, 88f, 0f, false, true, 96.13f, 62f)
                close()
            }
        }.build()
        return _NyTimesLogo!!
    }

@Suppress("ObjectPropertyName")
private var _NyTimesLogo: ImageVector? = null
