package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UserGear: ImageVector
    get() {
        if (_UserGear != null) {
            return _UserGear!!
        }
        _UserGear = ImageVector.Builder(
            name = "UserGear",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 100f)
                arcToRelative(60f, 60f, 0f, true, true, -60f, -60f)
                arcTo(60f, 60f, 0f, false, true, 168f, 100f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 157.68f)
                arcToRelative(68f, 68f, 0f, true, false, -71.9f, 0f)
                curveToRelative(-20.65f, 6.76f, -39.23f, 19.39f, -54.17f, 37.17f)
                arcToRelative(8f, 8f, 0f, true, false, 12.24f, 10.3f)
                curveTo(50.25f, 181.19f, 77.91f, 168f, 108f, 168f)
                reflectiveCurveToRelative(57.75f, 13.19f, 77.87f, 37.15f)
                arcToRelative(8f, 8f, 0f, false, false, 12.26f, -10.3f)
                curveTo(183.18f, 177.07f, 164.6f, 164.44f, 144f, 157.68f)
                close()
                moveTo(56f, 100f)
                arcToRelative(52f, 52f, 0f, true, true, 52f, 52f)
                arcTo(52.06f, 52.06f, 0f, false, true, 56f, 100f)
                close()
                moveToRelative(188.25f, 43.07f)
                lineToRelative(-4.66f, -2.69f)
                arcToRelative(23.6f, 23.6f, 0f, false, false, 0f, -8.76f)
                lineToRelative(4.66f, -2.69f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -13.86f)
                lineToRelative(-4.67f, 2.7f)
                arcToRelative(23.92f, 23.92f, 0f, false, false, -7.58f, -4.39f)
                verticalLineTo(108f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(5.38f)
                arcToRelative(23.92f, 23.92f, 0f, false, false, -7.58f, 4.39f)
                lineToRelative(-4.67f, -2.7f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, 13.86f)
                lineToRelative(4.66f, 2.69f)
                arcToRelative(23.6f, 23.6f, 0f, false, false, 0f, 8.76f)
                lineToRelative(-4.66f, 2.69f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 13.86f)
                lineToRelative(4.67f, -2.7f)
                arcToRelative(23.92f, 23.92f, 0f, false, false, 7.58f, 4.39f)
                verticalLineTo(164f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-5.38f)
                arcToRelative(23.92f, 23.92f, 0f, false, false, 7.58f, -4.39f)
                lineToRelative(4.67f, 2.7f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, 4f, 1.07f)
                arcToRelative(8f, 8f, 0f, false, false, 4f, -14.93f)
                close()
                moveTo(216f, 144f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 216f, 144f)
                close()
            }
        }.build()
        return _UserGear!!
    }

@Suppress("ObjectPropertyName")
private var _UserGear: ImageVector? = null
