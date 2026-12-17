package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Broom: ImageVector
    get() {
        if (_Broom != null) {
            return _Broom!!
        }
        _Broom = ImageVector.Builder(
            name = "Broom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.5f, 216.81f)
                curveToRelative(-22.56f, -11f, -35.5f, -34.58f, -35.5f, -64.8f)
                verticalLineTo(134.73f)
                arcToRelative(15.94f, 15.94f, 0f, false, false, -10.09f, -14.87f)
                lineTo(165f, 110f)
                arcToRelative(8f, 8f, 0f, false, true, -4.48f, -10.34f)
                lineToRelative(21.32f, -53f)
                arcToRelative(28f, 28f, 0f, false, false, -16.1f, -37f)
                arcToRelative(28.14f, 28.14f, 0f, false, false, -35.82f, 16f)
                arcToRelative(0.61f, 0.61f, 0f, false, false, 0f, 0.12f)
                lineTo(108.9f, 79f)
                arcToRelative(8f, 8f, 0f, false, true, -10.37f, 4.49f)
                lineTo(73.11f, 73.14f)
                arcTo(15.89f, 15.89f, 0f, false, false, 55.74f, 76.8f)
                curveTo(34.68f, 98.45f, 24f, 123.75f, 24f, 152f)
                arcToRelative(111.45f, 111.45f, 0f, false, false, 31.18f, 77.53f)
                arcTo(8f, 8f, 0f, false, false, 61f, 232f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 3.5f, -15.19f)
                close()
                moveTo(115.11f, 216f)
                arcToRelative(87.53f, 87.53f, 0f, false, true, -24.34f, -42f)
                arcToRelative(8f, 8f, 0f, false, false, -15.49f, 4f)
                arcToRelative(105.16f, 105.16f, 0f, false, false, 18.36f, 38f)
                horizontalLineTo(64.44f)
                arcTo(95.54f, 95.54f, 0f, false, true, 40f, 152f)
                arcToRelative(85.9f, 85.9f, 0f, false, true, 7.73f, -36.29f)
                lineToRelative(137.8f, 55.12f)
                curveToRelative(3f, 18f, 10.56f, 33.48f, 21.89f, 45.16f)
                close()
            }
        }.build()
        return _Broom!!
    }

@Suppress("ObjectPropertyName")
private var _Broom: ImageVector? = null
