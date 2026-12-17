package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Motorcycle: ImageVector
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
            ) {
                moveTo(216f, 122f)
                arcToRelative(38.48f, 38.48f, 0f, false, false, -7.87f, 0.82f)
                lineTo(200.9f, 104f)
                arcToRelative(57.83f, 57.83f, 0f, false, true, 15.1f, -2f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(195.51f)
                lineTo(181.6f, 53.85f)
                arcTo(6f, 6f, 0f, false, false, 176f, 50f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(27.88f)
                lineToRelative(10.77f, 28f)
                horizontalLineTo(152f)
                curveToRelative(-18f, 0f, -32.58f, 4.15f, -42.1f, 12f)
                arcTo(18.05f, 18.05f, 0f, false, true, 91f, 104.35f)
                curveTo(77.9f, 98.38f, 30.4f, 79.19f, 26f, 77.46f)
                lineToRelative(-5.72f, -2.24f)
                arcTo(14.66f, 14.66f, 0f, false, false, 16f, 74f)
                arcToRelative(6f, 6f, 0f, false, false, -2.15f, 11.6f)
                horizontalLineToRelative(0f)
                curveToRelative(0.46f, 0.18f, 47.13f, 18.26f, 72.23f, 29.67f)
                arcToRelative(30.12f, 30.12f, 0f, false, false, 31.47f, -4f)
                curveToRelative(7.34f, -6f, 19.25f, -9.25f, 34.46f, -9.25f)
                horizontalLineToRelative(24.89f)
                arcToRelative(70f, 70f, 0f, false, false, -28.32f, 39.13f)
                arcTo(17.85f, 17.85f, 0f, false, true, 131.32f, 154f)
                horizontalLineTo(77.52f)
                arcToRelative(38f, 38f, 0f, true, false, 0f, 12f)
                horizontalLineToRelative(53.8f)
                arcToRelative(29.9f, 29.9f, 0f, false, false, 28.81f, -21.64f)
                arcToRelative(58f, 58f, 0f, false, true, 29.58f, -36f)
                lineToRelative(7.23f, 18.8f)
                arcTo(38f, 38f, 0f, true, false, 216f, 122f)
                close()
                moveTo(40f, 166f)
                horizontalLineTo(65.29f)
                arcToRelative(26f, 26f, 0f, true, true, 0f, -12f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(176f, 20f)
                arcToRelative(26f, 26f, 0f, false, true, -14.68f, -47.45f)
                lineToRelative(9.08f, 23.6f)
                arcToRelative(6f, 6f, 0f, false, false, 11.2f, -4.3f)
                lineToRelative(-9.08f, -23.61f)
                arcTo(26.64f, 26.64f, 0f, false, true, 216f, 134f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, 52f)
                close()
            }
        }.build()
        return _Motorcycle!!
    }

@Suppress("ObjectPropertyName")
private var _Motorcycle: ImageVector? = null
