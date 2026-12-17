package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Goggles: ImageVector
    get() {
        if (_Goggles != null) {
            return _Goggles!!
        }
        _Goggles = ImageVector.Builder(
            name = "Goggles",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(254f, 136f)
                arcToRelative(70.08f, 70.08f, 0f, false, false, -70f, -70f)
                horizontalLineTo(72f)
                arcTo(70.08f, 70.08f, 0f, false, false, 2f, 136f)
                arcToRelative(22f, 22f, 0f, false, false, 16.68f, 21.35f)
                curveToRelative(2.06f, 8.24f, 8.85f, 16.06f, 19.64f, 22.44f)
                reflectiveCurveTo(61.87f, 190f, 72f, 190f)
                arcToRelative(38.05f, 38.05f, 0f, false, false, 37.52f, -32f)
                horizontalLineToRelative(37f)
                arcTo(38.05f, 38.05f, 0f, false, false, 184f, 190f)
                curveToRelative(10.13f, 0f, 23f, -3.91f, 33.68f, -10.21f)
                reflectiveCurveToRelative(17.58f, -14.2f, 19.64f, -22.44f)
                arcTo(22f, 22f, 0f, false, false, 254f, 136f)
                close()
                moveTo(44.43f, 169.46f)
                curveTo(35.26f, 164f, 30f, 157.67f, 30f, 152f)
                curveToRelative(0f, -6.64f, 6.77f, -13.19f, 15.45f, -18.06f)
                lineToRelative(40.19f, 40.18f)
                arcTo(25.81f, 25.81f, 0f, false, true, 72f, 178f)
                curveTo(64.14f, 178f, 53.06f, 174.57f, 44.43f, 169.46f)
                close()
                moveToRelative(49.69f, -3.82f)
                lineTo(57.24f, 128.75f)
                arcTo(48.84f, 48.84f, 0f, false, true, 72f, 126f)
                arcToRelative(26f, 26f, 0f, false, true, 22.12f, 39.64f)
                close()
                moveTo(158f, 152f)
                arcToRelative(25.89f, 25.89f, 0f, false, true, 7.39f, -18.13f)
                lineTo(204.55f, 173f)
                curveToRelative(-7.07f, 3.07f, -14.63f, 5f, -20.55f, 5f)
                arcTo(26f, 26f, 0f, false, true, 158f, 152f)
                close()
                moveToRelative(57.46f, 15f)
                lineToRelative(-39.65f, -39.64f)
                arcTo(25.84f, 25.84f, 0f, false, true, 184f, 126f)
                curveToRelative(7.86f, 0f, 18.94f, 3.43f, 27.57f, 8.54f)
                curveTo(220.74f, 140f, 226f, 146.33f, 226f, 152f)
                curveTo(226f, 157.32f, 221.65f, 162.58f, 215.46f, 167f)
                close()
                moveToRelative(21.31f, -22.18f)
                curveToRelative(-2.57f, -7.56f, -9.12f, -14.68f, -19.09f, -20.58f)
                curveTo(207f, 117.91f, 194.13f, 114f, 184f, 114f)
                arcToRelative(38.05f, 38.05f, 0f, false, false, -37.52f, 32f)
                horizontalLineToRelative(-37f)
                arcTo(38.05f, 38.05f, 0f, false, false, 72f, 114f)
                curveToRelative(-10.13f, 0f, -23f, 3.91f, -33.68f, 10.21f)
                curveToRelative(-10f, 5.9f, -16.52f, 13f, -19.09f, 20.58f)
                arcTo(10f, 10f, 0f, false, true, 14f, 136f)
                arcTo(58.07f, 58.07f, 0f, false, true, 72f, 78f)
                horizontalLineTo(184f)
                arcToRelative(58.07f, 58.07f, 0f, false, true, 58f, 58f)
                arcTo(10f, 10f, 0f, false, true, 236.77f, 144.79f)
                close()
            }
        }.build()
        return _Goggles!!
    }

@Suppress("ObjectPropertyName")
private var _Goggles: ImageVector? = null
