package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Warning: ImageVector
    get() {
        if (_Warning != null) {
            return _Warning!!
        }
        _Warning = ImageVector.Builder(
            name = "Warning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(215.46f, 216f)
                horizontalLineTo(40.54f)
                curveTo(27.92f, 216f, 20f, 202.79f, 26.13f, 192.09f)
                lineTo(113.59f, 40.22f)
                curveToRelative(6.3f, -11f, 22.52f, -11f, 28.82f, 0f)
                lineToRelative(87.46f, 151.87f)
                curveTo(236f, 202.79f, 228.08f, 216f, 215.46f, 216f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.8f, 188.09f)
                lineTo(149.35f, 36.22f)
                horizontalLineToRelative(0f)
                arcToRelative(24.76f, 24.76f, 0f, false, false, -42.7f, 0f)
                lineTo(19.2f, 188.09f)
                arcToRelative(23.51f, 23.51f, 0f, false, false, 0f, 23.72f)
                arcTo(24.35f, 24.35f, 0f, false, false, 40.55f, 224f)
                horizontalLineToRelative(174.9f)
                arcToRelative(24.35f, 24.35f, 0f, false, false, 21.33f, -12.19f)
                arcTo(23.51f, 23.51f, 0f, false, false, 236.8f, 188.09f)
                close()
                moveTo(222.93f, 203.8f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -7.48f, 4.2f)
                horizontalLineTo(40.55f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -7.48f, -4.2f)
                arcToRelative(7.59f, 7.59f, 0f, false, true, 0f, -7.72f)
                lineTo(120.52f, 44.21f)
                arcToRelative(8.75f, 8.75f, 0f, false, true, 15f, 0f)
                lineToRelative(87.45f, 151.87f)
                arcTo(7.59f, 7.59f, 0f, false, true, 222.93f, 203.8f)
                close()
                moveTo(120f, 144f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(20f, 36f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 180f)
                close()
            }
        }.build()
        return _Warning!!
    }

@Suppress("ObjectPropertyName")
private var _Warning: ImageVector? = null
