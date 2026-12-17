package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.TheaterComedy: ImageVector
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
                moveTo(11f, 2f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(3.31f)
                curveTo(14.55f, 9.8f, 15.64f, 9f, 16.99f, 9f)
                curveToRelative(1.38f, 0f, 2.5f, 0.84f, 2.5f, 1.88f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(3.56f)
                curveToRelative(0.76f, 0.36f, 1.61f, 0.56f, 2.5f, 0.56f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                verticalLineTo(2f)
                horizontalLineTo(11f)
                close()
                moveToRelative(4f, 5.5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(4f, 0f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 16f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                verticalLineTo(9f)
                horizontalLineTo(1f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(6f, 1.88f)
                curveToRelative(-1.38f, 0f, -2.5f, -0.84f, -2.5f, -1.88f)
                horizontalLineToRelative(5f)
                curveToRelative(0f, 1.04f, -1.12f, 1.88f, -2.5f, 1.88f)
                close()
                moveToRelative(2f, -5.38f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(-4f, 0f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
            }
        }.build()
        return _TheaterComedy!!
    }

@Suppress("ObjectPropertyName")
private var _TheaterComedy: ImageVector? = null
