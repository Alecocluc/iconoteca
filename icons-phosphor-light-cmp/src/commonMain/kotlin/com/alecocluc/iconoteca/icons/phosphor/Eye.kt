package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Eye: ImageVector
    get() {
        if (_Eye != null) {
            return _Eye!!
        }
        _Eye = ImageVector.Builder(
            name = "Eye",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245.48f, 125.57f)
                curveToRelative(-0.34f, -0.78f, -8.66f, -19.23f, -27.24f, -37.81f)
                curveTo(201f, 70.54f, 171.38f, 50f, 128f, 50f)
                reflectiveCurveTo(55f, 70.54f, 37.76f, 87.76f)
                curveToRelative(-18.58f, 18.58f, -26.9f, 37f, -27.24f, 37.81f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 4.88f)
                curveToRelative(0.34f, 0.77f, 8.66f, 19.22f, 27.24f, 37.8f)
                curveTo(55f, 185.47f, 84.62f, 206f, 128f, 206f)
                reflectiveCurveToRelative(73f, -20.53f, 90.24f, -37.75f)
                curveToRelative(18.58f, -18.58f, 26.9f, -37f, 27.24f, -37.8f)
                arcTo(6f, 6f, 0f, false, false, 245.48f, 125.57f)
                close()
                moveTo(128f, 194f)
                curveToRelative(-31.38f, 0f, -58.78f, -11.42f, -81.45f, -33.93f)
                arcTo(134.77f, 134.77f, 0f, false, true, 22.69f, 128f)
                arcTo(134.56f, 134.56f, 0f, false, true, 46.55f, 95.94f)
                curveTo(69.22f, 73.42f, 96.62f, 62f, 128f, 62f)
                reflectiveCurveToRelative(58.78f, 11.42f, 81.45f, 33.94f)
                arcTo(134.56f, 134.56f, 0f, false, true, 233.31f, 128f)
                curveTo(226.94f, 140.21f, 195f, 194f, 128f, 194f)
                close()
                moveToRelative(0f, -112f)
                arcToRelative(46f, 46f, 0f, true, false, 46f, 46f)
                arcTo(46.06f, 46.06f, 0f, false, false, 128f, 82f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 128f, 162f)
                close()
            }
        }.build()
        return _Eye!!
    }

@Suppress("ObjectPropertyName")
private var _Eye: ImageVector? = null
