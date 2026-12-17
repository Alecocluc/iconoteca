package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NyTimesLogo: ImageVector
    get() {
        if (_NyTimesLogo != null) {
            return _NyTimesLogo!!
        }
        _NyTimesLogo = ImageVector.Builder(
            name = "NyTimesLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 138f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 172f, 138f)
                close()
                moveToRelative(13.46f, -36.56f)
                lineTo(119.24f, 70.53f)
                arcTo(74f, 74f, 0f, false, false, 54f, 144f)
                curveToRelative(0f, 0.22f, 0f, 0.44f, 0f, 0.66f)
                lineToRelative(71.16f, -37.95f)
                arcTo(6f, 6f, 0f, false, true, 134f, 112f)
                verticalLineTo(217.76f)
                arcToRelative(73.63f, 73.63f, 0f, false, false, 64.61f, -51.56f)
                arcToRelative(6f, 6f, 0f, false, true, 11.45f, 3.6f)
                arcTo(86f, 86f, 0f, true, true, 54.57f, 99.23f)
                arcTo(34f, 34f, 0f, false, true, 68f, 34f)
                arcToRelative(6f, 6f, 0f, false, true, 2.54f, 0.56f)
                lineTo(189.26f, 90f)
                arcTo(22f, 22f, 0f, false, false, 188f, 46f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                arcToRelative(34f, 34f, 0f, false, true, 0f, 68f)
                arcTo(6f, 6f, 0f, false, true, 185.46f, 101.44f)
                close()
                moveTo(102f, 213.27f)
                arcToRelative(73.47f, 73.47f, 0f, false, false, 20f, 4.47f)
                verticalLineTo(122f)
                lineToRelative(-20f, 10.67f)
                close()
                moveTo(55.27f, 157.59f)
                arcTo(74.22f, 74.22f, 0f, false, false, 90f, 207.47f)
                verticalLineToRelative(-68.4f)
                close()
                moveToRelative(46.14f, -95.38f)
                lineTo(66.74f, 46f)
                arcToRelative(22f, 22f, 0f, false, false, -4.93f, 43.05f)
                curveToRelative(0.86f, -1f, 1.75f, -2.06f, 2.67f, -3.07f)
                arcTo(86f, 86f, 0f, false, true, 101.41f, 62.21f)
                close()
            }
        }.build()
        return _NyTimesLogo!!
    }

@Suppress("ObjectPropertyName")
private var _NyTimesLogo: ImageVector? = null
