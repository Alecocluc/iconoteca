package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.TheaterComedy: ImageVector
    get() {
        if (_TheaterComedy != null) {
            return _TheaterComedy!!
        }
        _TheaterComedy = ImageVector.Builder(
            name = "TheaterComedy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 16.5f)
                curveTo(2f, 19.54f, 4.46f, 22f, 7.5f, 22f)
                reflectiveCurveToRelative(5.5f, -2.46f, 5.5f, -5.5f)
                verticalLineTo(10f)
                horizontalLineTo(2f)
                verticalLineToRelative(6.5f)
                close()
                moveToRelative(5.5f, 2f)
                curveTo(6.12f, 18.5f, 5f, 17.83f, 5f, 17f)
                horizontalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -1.12f, 1.5f, -2.5f, 1.5f)
                close()
                moveTo(10f, 13f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(-5f, 0f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, -0.83f, 1.12f, -1.5f, 2.5f, -1.5f)
                reflectiveCurveToRelative(2.5f, 0.67f, 2.5f, 1.5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(2.89f)
                curveToRelative(0.75f, 0.38f, 1.6f, 0.61f, 2.5f, 0.61f)
                curveToRelative(3.04f, 0f, 5.5f, -2.46f, 5.5f, -5.5f)
                verticalLineTo(3f)
                horizontalLineTo(11f)
                close()
                moveToRelative(3f, 5.08f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                curveToRelative(0f, 0.56f, -0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(5f, 0f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                curveToRelative(0f, 0.56f, -0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _TheaterComedy!!
    }

@Suppress("ObjectPropertyName")
private var _TheaterComedy: ImageVector? = null
