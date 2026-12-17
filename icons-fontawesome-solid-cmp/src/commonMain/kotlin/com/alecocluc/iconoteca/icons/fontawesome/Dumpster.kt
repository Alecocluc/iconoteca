package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Dumpster: ImageVector
    get() {
        if (_Dumpster != null) {
            return _Dumpster!!
        }
        _Dumpster = ImageVector.Builder(
            name = "Dumpster",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132.3f, 64f)
                lineTo(106.7f, 192f)
                lineTo(24f, 192f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -4.1f)
                curveToRelative(0f, -2.6f, 0.4f, -5.1f, 1.2f, -7.6f)
                lineTo(26.5f, 80.4f)
                curveTo(29.8f, 70.6f, 39f, 64f, 49.3f, 64f)
                lineToRelative(83f, 0f)
                close()
                moveToRelative(23.4f, 128f)
                lineToRelative(25.6f, -128f)
                lineToRelative(82.7f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(-108.3f, 0f)
                close()
                moveTo(312f, 64f)
                lineToRelative(82.7f, 0f)
                lineToRelative(25.6f, 128f)
                lineToRelative(-108.3f, 0f)
                lineToRelative(0f, -128f)
                close()
                moveToRelative(131.7f, 0f)
                lineToRelative(83f, 0f)
                curveToRelative(10.3f, 0f, 19.5f, 6.6f, 22.8f, 16.4f)
                lineToRelative(25.3f, 75.9f)
                curveToRelative(0.8f, 2.4f, 1.2f, 5f, 1.2f, 7.6f)
                lineToRelative(0f, 4.1f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineToRelative(-82.7f, 0f)
                lineToRelative(-25.6f, -128f)
                close()
                moveTo(25.7f, 240f)
                lineToRelative(524.7f, 0f)
                curveToRelative(-0.4f, 2.1f, -13.3f, 73.4f, -38.9f, 213.7f)
                curveToRelative(-3f, 16.3f, -17.9f, 27.6f, -34.4f, 26.1f)
                reflectiveCurveTo(448f, 464.6f, 448f, 448f)
                lineToRelative(0f, -16f)
                lineToRelative(-320f, 0f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 16.6f, -12.6f, 30.4f, -29.1f, 31.9f)
                reflectiveCurveTo(67.5f, 470f, 64.5f, 453.7f)
                curveTo(39f, 313.3f, 26f, 242.1f, 25.7f, 240f)
                close()
            }
        }.build()
        return _Dumpster!!
    }

@Suppress("ObjectPropertyName")
private var _Dumpster: ImageVector? = null
