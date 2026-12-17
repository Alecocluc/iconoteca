package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TheaterComedy: ImageVector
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
                moveTo(21f, 2f)
                horizontalLineToRelative(-8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(4.95f)
                curveToRelative(1.04f, 0.48f, 2.24f, 0.68f, 3.5f, 0.47f)
                curveToRelative(2.93f, -0.49f, 5f, -3.17f, 5f, -6.14f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-7f, 4.5f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                close()
                moveToRelative(4.85f, 4.38f)
                horizontalLineToRelative(-3.72f)
                curveToRelative(-0.38f, 0f, -0.63f, -0.41f, -0.44f, -0.75f)
                curveToRelative(0.39f, -0.66f, 1.27f, -1.13f, 2.3f, -1.13f)
                reflectiveCurveToRelative(1.91f, 0.47f, 2.3f, 1.14f)
                curveToRelative(0.19f, 0.33f, -0.06f, 0.74f, -0.44f, 0.74f)
                close()
                moveTo(19f, 7.5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 9f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(4.79f)
                curveToRelative(0f, 3.05f, 2.19f, 5.77f, 5.21f, 6.16f)
                curveTo(9.87f, 22.42f, 13f, 19.57f, 13f, 16f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-7f, 4.5f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                close()
                moveToRelative(5.3f, 3.25f)
                curveToRelative(-0.38f, 0.67f, -1.27f, 1.14f, -2.3f, 1.14f)
                reflectiveCurveToRelative(-1.91f, -0.47f, -2.3f, -1.14f)
                curveToRelative(-0.19f, -0.34f, 0.06f, -0.75f, 0.44f, -0.75f)
                horizontalLineToRelative(3.72f)
                curveToRelative(0.38f, 0f, 0.63f, 0.41f, 0.44f, 0.75f)
                close()
                moveTo(9f, 14.5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _TheaterComedy!!
    }

@Suppress("ObjectPropertyName")
private var _TheaterComedy: ImageVector? = null
