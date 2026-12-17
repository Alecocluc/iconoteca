package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.UserGear: ImageVector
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
            ) {
                moveTo(198.13f, 194.85f)
                arcTo(8f, 8f, 0f, false, true, 192f, 208f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -6.12f, -13.15f)
                curveToRelative(14.94f, -17.78f, 33.52f, -30.41f, 54.17f, -37.17f)
                arcToRelative(68f, 68f, 0f, true, true, 71.9f, 0f)
                curveTo(164.6f, 164.44f, 183.18f, 177.07f, 198.13f, 194.85f)
                close()
                moveTo(247.18f, 154f)
                arcToRelative(8f, 8f, 0f, false, true, -6.94f, 4f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, -4f, -1.07f)
                lineToRelative(-4.67f, -2.7f)
                arcToRelative(23.92f, 23.92f, 0f, false, true, -7.58f, 4.39f)
                verticalLineTo(164f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineToRelative(-5.38f)
                arcToRelative(23.92f, 23.92f, 0f, false, true, -7.58f, -4.39f)
                lineToRelative(-4.67f, 2.7f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, -4f, 1.07f)
                arcToRelative(8f, 8f, 0f, false, true, -4f, -14.93f)
                lineToRelative(4.66f, -2.69f)
                arcToRelative(23.6f, 23.6f, 0f, false, true, 0f, -8.76f)
                lineToRelative(-4.66f, -2.69f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -13.86f)
                lineToRelative(4.67f, 2.7f)
                arcToRelative(23.92f, 23.92f, 0f, false, true, 7.58f, -4.39f)
                verticalLineTo(108f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(5.38f)
                arcToRelative(23.92f, 23.92f, 0f, false, true, 7.58f, 4.39f)
                lineToRelative(4.67f, -2.7f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 13.86f)
                lineToRelative(-4.66f, 2.69f)
                arcToRelative(23.6f, 23.6f, 0f, false, true, 0f, 8.76f)
                lineToRelative(4.66f, 2.69f)
                arcTo(8f, 8f, 0f, false, true, 247.18f, 154f)
                close()
                moveTo(216f, 144f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 216f, 144f)
                close()
            }
        }.build()
        return _UserGear!!
    }

@Suppress("ObjectPropertyName")
private var _UserGear: ImageVector? = null
