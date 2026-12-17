package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Motorcycle: ImageVector
    get() {
        if (_Motorcycle != null) {
            return _Motorcycle!!
        }
        _Motorcycle = ImageVector.Builder(
            name = "Motorcycle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(248f, 160f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 248f, 160f)
                close()
                moveTo(40f, 128f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 40f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 120f)
                arcToRelative(41f, 41f, 0f, false, false, -6.6f, 0.55f)
                lineToRelative(-5.82f, -15.14f)
                arcTo(55.64f, 55.64f, 0f, false, true, 216f, 104f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(196.88f)
                lineTo(183.47f, 53.13f)
                arcTo(8f, 8f, 0f, false, false, 176f, 48f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(26.51f)
                lineToRelative(9.23f, 24f)
                horizontalLineTo(152f)
                curveToRelative(-18.5f, 0f, -33.5f, 4.31f, -43.37f, 12.46f)
                arcToRelative(16f, 16f, 0f, false, true, -16.76f, 2.07f)
                curveTo(81.29f, 97.72f, 31.13f, 77.33f, 26.71f, 75.6f)
                lineTo(21f, 73.36f)
                arcTo(17.74f, 17.74f, 0f, false, false, 16f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, -2.87f, 15.46f)
                horizontalLineToRelative(0f)
                curveToRelative(0.46f, 0.18f, 47.19f, 18.3f, 72.13f, 29.63f)
                arcToRelative(32.15f, 32.15f, 0f, false, false, 33.56f, -4.29f)
                curveToRelative(4.86f, -4f, 14.57f, -8.8f, 33.19f, -8.8f)
                horizontalLineToRelative(18.82f)
                arcToRelative(71.74f, 71.74f, 0f, false, false, -24.17f, 36.59f)
                arcTo(15.86f, 15.86f, 0f, false, true, 131.32f, 152f)
                horizontalLineTo(79.2f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 16f)
                horizontalLineToRelative(52.12f)
                arcToRelative(31.91f, 31.91f, 0f, false, false, 30.74f, -23.1f)
                arcToRelative(56f, 56f, 0f, false, true, 26.59f, -33.72f)
                lineToRelative(5.82f, 15.13f)
                arcTo(40f, 40f, 0f, true, false, 216f, 120f)
                close()
                moveTo(40f, 168f)
                horizontalLineTo(62.62f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -16f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(176f, 16f)
                arcToRelative(24f, 24f, 0f, false, true, -15.58f, -42.23f)
                lineToRelative(8.11f, 21.1f)
                arcToRelative(8f, 8f, 0f, true, false, 14.94f, -5.74f)
                lineTo(215.35f, 136f)
                lineToRelative(0.65f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 48f)
                close()
            }
        }.build()
        return _Motorcycle!!
    }

@Suppress("ObjectPropertyName")
private var _Motorcycle: ImageVector? = null
