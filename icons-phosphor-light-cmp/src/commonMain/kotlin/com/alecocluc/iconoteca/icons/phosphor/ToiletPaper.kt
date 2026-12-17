package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ToiletPaper: ImageVector
    get() {
        if (_ToiletPaper != null) {
            return _ToiletPaper!!
        }
        _ToiletPaper = ImageVector.Builder(
            name = "ToiletPaper",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(74f, 120f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 74f, 120f)
                close()
                moveToRelative(164f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(112f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(178.48f)
                curveTo(89.65f, 195.49f, 77.6f, 206f, 64f, 206f)
                curveToRelative(-25.79f, 0f, -46f, -37.78f, -46f, -86f)
                reflectiveCurveTo(38.21f, 34f, 64f, 34f)
                horizontalLineTo(192f)
                curveTo(217.79f, 34f, 238f, 71.78f, 238f, 120f)
                close()
                moveTo(98f, 120f)
                curveToRelative(0f, -44.26f, -17.58f, -74f, -34f, -74f)
                reflectiveCurveTo(30f, 75.74f, 30f, 120f)
                reflectiveCurveToRelative(17.58f, 74f, 34f, 74f)
                reflectiveCurveTo(98f, 164.27f, 98f, 120f)
                close()
                moveToRelative(128f, 88f)
                verticalLineTo(126f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(17.88f)
                curveTo(224.37f, 73.08f, 207.67f, 46f, 192f, 46f)
                horizontalLineTo(87.76f)
                curveToRelative(12.57f, 13.92f, 21.09f, 38.74f, 22.12f, 68f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(110f)
                verticalLineToRelative(82f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(224f)
                arcTo(2f, 2f, 0f, false, false, 226f, 208f)
                close()
                moveToRelative(-50f, -94f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _ToiletPaper!!
    }

@Suppress("ObjectPropertyName")
private var _ToiletPaper: ImageVector? = null
