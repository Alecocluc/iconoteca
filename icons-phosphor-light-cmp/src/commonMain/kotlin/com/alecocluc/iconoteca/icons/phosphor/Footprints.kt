package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Footprints: ImageVector
    get() {
        if (_Footprints != null) {
            return _Footprints!!
        }
        _Footprints = ImageVector.Builder(
            name = "Footprints",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 162f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(12f)
                arcToRelative(34f, 34f, 0f, false, false, 68f, 0f)
                verticalLineTo(168f)
                arcTo(6f, 6f, 0f, false, false, 104f, 162f)
                close()
                moveToRelative(-6f, 18f)
                arcToRelative(22f, 22f, 0f, false, true, -44f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineTo(98f)
                close()
                moveTo(76f, 18f)
                curveTo(65.2f, 18f, 54.56f, 27.91f, 46f, 45.9f)
                curveToRelative(-13.66f, 28.82f, -18.29f, 71.53f, 0f, 93.9f)
                arcToRelative(6f, 6f, 0f, false, false, 4.65f, 2.2f)
                horizontalLineToRelative(50.53f)
                arcToRelative(6f, 6f, 0f, false, false, 4.65f, -2.2f)
                curveToRelative(18.32f, -22.37f, 13.69f, -65.08f, 0f, -93.9f)
                curveTo(97.41f, 27.91f, 86.77f, 18f, 76f, 18f)
                close()
                moveTo(98.23f, 130f)
                horizontalLineTo(53.74f)
                curveToRelative(-10.09f, -15.18f, -11.69f, -47.65f, 3.14f, -79f)
                curveTo(64.24f, 35.51f, 71.77f, 30f, 76f, 30f)
                reflectiveCurveToRelative(11.75f, 5.51f, 19.1f, 21f)
                curveTo(109.92f, 82.35f, 108.32f, 114.82f, 98.23f, 130f)
                close()
                moveTo(208f, 186f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(12f)
                arcToRelative(34f, 34f, 0f, false, false, 68f, 0f)
                verticalLineTo(192f)
                arcTo(6f, 6f, 0f, false, false, 208f, 186f)
                close()
                moveToRelative(-6f, 18f)
                arcToRelative(22f, 22f, 0f, false, true, -44f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(44f)
                close()
                moveToRelative(-47.27f, -38f)
                horizontalLineToRelative(50.53f)
                arcToRelative(6f, 6f, 0f, false, false, 4.65f, -2.2f)
                curveToRelative(18.32f, -22.37f, 13.69f, -65.08f, 0f, -93.9f)
                curveTo(201.44f, 51.91f, 190.8f, 42f, 180f, 42f)
                reflectiveCurveToRelative(-21.43f, 9.91f, -30f, 27.9f)
                curveToRelative(-13.66f, 28.82f, -18.29f, 71.53f, 0f, 93.9f)
                arcTo(6f, 6f, 0f, false, false, 154.75f, 166f)
                close()
                moveToRelative(6.17f, -91f)
                curveToRelative(7.35f, -15.53f, 14.88f, -21f, 19.1f, -21f)
                reflectiveCurveToRelative(11.74f, 5.51f, 19.1f, 21f)
                curveToRelative(14.83f, 31.31f, 13.23f, 63.78f, 3.14f, 79f)
                horizontalLineTo(157.77f)
                curveTo(147.68f, 138.82f, 146.08f, 106.35f, 160.92f, 75f)
                close()
            }
        }.build()
        return _Footprints!!
    }

@Suppress("ObjectPropertyName")
private var _Footprints: ImageVector? = null
