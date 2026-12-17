package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Carrot: ImageVector
    get() {
        if (_Carrot != null) {
            return _Carrot!!
        }
        _Carrot = ImageVector.Builder(
            name = "Carrot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(183.6f, 151.6f)
                curveTo(144f, 192f, 43.81f, 223f, 43.81f, 223f)
                arcTo(8f, 8f, 0f, false, true, 33f, 212.19f)
                reflectiveCurveTo(64f, 112f, 104.4f, 72.4f)
                arcToRelative(56f, 56f, 0f, false, true, 79.2f, 79.2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 64f)
                horizontalLineTo(203.31f)
                lineToRelative(26.35f, -26.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(192f, 52.69f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(56.57f)
                arcToRelative(64f, 64f, 0f, false, false, -77.2f, 10.12f)
                lineToRelative(0f, 0f)
                lineToRelative(0f, 0f)
                lineToRelative(0f, 0f)
                curveToRelative(-40.1f, 39.39f, -70.25f, 133.08f, -73.19f, 142.45f)
                arcToRelative(16f, 16f, 0f, false, false, 21.26f, 21.26f)
                curveToRelative(9.37f, -2.94f, 103.18f, -33.13f, 142.47f, -73.21f)
                arcTo(64f, 64f, 0f, false, false, 199.43f, 80f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-54.12f, 82f)
                curveToRelative(-8.94f, 9.12f, -21.25f, 17.8f, -34.85f, 25.73f)
                lineToRelative(-25.38f, -25.39f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(22.09f, 22.09f)
                curveToRelative(-40.87f, 21.19f, -86.32f, 35.42f, -87f, 35.63f)
                arcTo(7.93f, 7.93f, 0f, false, false, 40f, 216f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, 0.59f, -1.41f)
                curveToRelative(0.29f, -0.93f, 28f, -89.58f, 64f, -130.67f)
                lineToRelative(33.77f, 33.77f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(116.18f, 72.88f)
                arcTo(48f, 48f, 0f, false, true, 177.88f, 146f)
                close()
            }
        }.build()
        return _Carrot!!
    }

@Suppress("ObjectPropertyName")
private var _Carrot: ImageVector? = null
