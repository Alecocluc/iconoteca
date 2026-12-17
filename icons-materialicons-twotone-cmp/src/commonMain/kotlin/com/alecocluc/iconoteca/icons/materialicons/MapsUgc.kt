package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MapsUgc: ImageVector
    get() {
        if (_MapsUgc != null) {
            return _MapsUgc!!
        }
        _MapsUgc = ImageVector.Builder(
            name = "MapsUgc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(4.41f, 0f, 8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                curveToRelative(-1.18f, 0f, -2.34f, -0.26f, -3.43f, -0.78f)
                curveToRelative(-0.27f, -0.13f, -0.56f, -0.19f, -0.86f, -0.19f)
                curveToRelative(-0.19f, 0f, -0.38f, 0.03f, -0.56f, 0.08f)
                lineToRelative(-3.2f, 0.94f)
                lineToRelative(0.94f, -3.2f)
                curveToRelative(0.14f, -0.47f, 0.1f, -0.98f, -0.11f, -1.42f)
                arcTo(7.925f, 7.925f, 0f, false, true, 4f, 12f)
                curveToRelative(0f, -4.41f, 3.59f, -8f, 8f, -8f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveToRelative(4.41f, 0f, 8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                curveToRelative(-1.18f, 0f, -2.34f, -0.26f, -3.43f, -0.78f)
                curveToRelative(-0.27f, -0.13f, -0.56f, -0.19f, -0.86f, -0.19f)
                curveToRelative(-0.19f, 0f, -0.38f, 0.03f, -0.56f, 0.08f)
                lineToRelative(-3.2f, 0.94f)
                lineToRelative(0.94f, -3.2f)
                curveToRelative(0.14f, -0.47f, 0.1f, -0.98f, -0.11f, -1.42f)
                arcTo(7.925f, 7.925f, 0f, false, true, 4f, 12f)
                curveToRelative(0f, -4.41f, 3.59f, -8f, 8f, -8f)
                moveToRelative(0f, -2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                curveToRelative(0f, 1.54f, 0.36f, 2.98f, 0.97f, 4.29f)
                lineTo(1f, 23f)
                lineToRelative(6.71f, -1.97f)
                curveToRelative(1.31f, 0.61f, 2.75f, 0.97f, 4.29f, 0.97f)
                curveToRelative(5.52f, 0f, 10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _MapsUgc!!
    }

@Suppress("ObjectPropertyName")
private var _MapsUgc: ImageVector? = null
