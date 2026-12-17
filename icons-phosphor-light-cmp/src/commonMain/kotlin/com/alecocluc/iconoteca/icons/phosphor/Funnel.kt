package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Funnel: ImageVector
    get() {
        if (_Funnel != null) {
            return _Funnel!!
        }
        _Funnel = ImageVector.Builder(
            name = "Funnel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.77f, 50.34f)
                arcTo(13.8f, 13.8f, 0f, false, false, 216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 29.67f, 65.42f)
                lineToRelative(0.06f, 0.07f)
                lineTo(97.46f, 137.8f)
                arcToRelative(2f, 2f, 0f, false, true, 0.54f, 1.37f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 21.77f, 11.64f)
                lineToRelative(32f, -21.33f)
                arcTo(14f, 14f, 0f, false, false, 158f, 194.66f)
                verticalLineTo(139.17f)
                arcToRelative(2f, 2f, 0f, false, true, 0.54f, -1.37f)
                lineToRelative(67.79f, -72.38f)
                arcTo(13.82f, 13.82f, 0f, false, false, 228.77f, 50.34f)
                close()
                moveToRelative(-11.26f, 6.94f)
                lineTo(149.78f, 129.6f)
                arcToRelative(13.93f, 13.93f, 0f, false, false, -3.78f, 9.57f)
                verticalLineToRelative(55.49f)
                arcToRelative(2f, 2f, 0f, false, true, -0.89f, 1.67f)
                lineToRelative(-32f, 21.33f)
                arcTo(2f, 2f, 0f, false, true, 110f, 216f)
                verticalLineTo(139.17f)
                arcToRelative(14f, 14f, 0f, false, false, -3.78f, -9.58f)
                lineTo(38.53f, 57.32f)
                arcTo(2f, 2f, 0f, false, true, 40f, 54f)
                horizontalLineTo(216f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, 1.83f, 1.19f)
                arcTo(1.86f, 1.86f, 0f, false, true, 217.51f, 57.28f)
                close()
            }
        }.build()
        return _Funnel!!
    }

@Suppress("ObjectPropertyName")
private var _Funnel: ImageVector? = null
