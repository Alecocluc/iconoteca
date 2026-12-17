package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Champagne: ImageVector
    get() {
        if (_Champagne != null) {
            return _Champagne!!
        }
        _Champagne = ImageVector.Builder(
            name = "Champagne",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 20f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 184f, 20f)
                close()
                moveTo(164.12f, 73.23f)
                curveToRelative(7.26f, 44.25f, 4.35f, 75.76f, -8.66f, 93.66f)
                arcTo(39.94f, 39.94f, 0f, false, true, 128f, 183.42f)
                verticalLineTo(232f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                verticalLineTo(183.42f)
                arcToRelative(40f, 40f, 0f, false, true, -27.46f, -16.53f)
                curveToRelative(-13f, -17.9f, -15.91f, -49.41f, -8.65f, -93.66f)
                arcTo(451f, 451f, 0f, false, true, 90.1f, 13.53f)
                arcTo(8f, 8f, 0f, false, true, 97.71f, 8f)
                horizontalLineTo(142.3f)
                arcToRelative(8f, 8f, 0f, false, true, 7.61f, 5.53f)
                arcTo(451f, 451f, 0f, false, true, 164.12f, 73.23f)
                close()
                moveTo(93.8f, 64f)
                horizontalLineToRelative(52.4f)
                curveToRelative(-3f, -15.58f, -6.72f, -29.81f, -9.78f, -40f)
                horizontalLineTo(103.59f)
                curveTo(100.53f, 34.19f, 96.83f, 48.42f, 93.8f, 64f)
                close()
                moveTo(149f, 80f)
                horizontalLineTo(91f)
                curveToRelative(-4.49f, 30f, -5.14f, 61.54f, 6.45f, 77.49f)
                curveTo(102.63f, 164.56f, 110f, 168f, 120f, 168f)
                reflectiveCurveToRelative(17.38f, -3.44f, 22.52f, -10.51f)
                curveTo(154.1f, 141.54f, 153.46f, 110f, 149f, 80f)
                close()
                moveToRelative(71f, -40f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 220f, 40f)
                close()
                moveTo(196f, 88f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 196f, 88f)
                close()
            }
        }.build()
        return _Champagne!!
    }

@Suppress("ObjectPropertyName")
private var _Champagne: ImageVector? = null
