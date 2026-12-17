package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Carrot: ImageVector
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
            ) {
                moveTo(232f, 66f)
                horizontalLineTo(198.48f)
                lineToRelative(29.76f, -29.76f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, -8.48f)
                lineTo(190f, 57.52f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(60.15f)
                arcToRelative(62f, 62f, 0f, false, false, -77.8f, 8f)
                lineToRelative(0f, 0f)
                horizontalLineToRelative(0f)
                curveTo(60.17f, 107.4f, 30.05f, 201.45f, 27.38f, 210f)
                arcToRelative(14f, 14f, 0f, false, false, 18.67f, 18.67f)
                curveToRelative(8.5f, -2.67f, 102.62f, -32.81f, 141.79f, -72.77f)
                arcToRelative(62f, 62f, 0f, false, false, 8f, -77.84f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-52.69f, 81.41f)
                curveTo(170f, 157f, 157f, 166f, 142.69f, 174.24f)
                lineToRelative(-26.46f, -26.47f)
                arcToRelative(6f, 6f, 0f, true, false, -8.49f, 8.49f)
                lineToRelative(24f, 24f)
                curveToRelative(-41.69f, 22f, -89f, 36.82f, -89.73f, 37f)
                arcToRelative(6.57f, 6.57f, 0f, false, false, -1.06f, 0.44f)
                arcToRelative(2f, 2f, 0f, false, true, -2.7f, -2.7f)
                arcTo(6.57f, 6.57f, 0f, false, false, 38.7f, 214f)
                curveTo(39f, 213f, 67.55f, 121.72f, 104.48f, 81f)
                lineToRelative(35.27f, 35.26f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, -8.48f)
                lineToRelative(-35.1f, -35.1f)
                arcToRelative(50f, 50f, 0f, false, true, 66.18f, 74.74f)
                close()
            }
        }.build()
        return _Carrot!!
    }

@Suppress("ObjectPropertyName")
private var _Carrot: ImageVector? = null
