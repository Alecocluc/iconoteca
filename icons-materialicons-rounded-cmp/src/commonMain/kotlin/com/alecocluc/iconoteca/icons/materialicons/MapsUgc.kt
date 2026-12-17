package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MapsUgc: ImageVector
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
            ) {
                moveTo(12f, 4f)
                curveToRelative(4.97f, 0f, 8.9f, 4.56f, 7.82f, 9.72f)
                curveToRelative(-0.68f, 3.23f, -3.4f, 5.74f, -6.67f, 6.2f)
                curveToRelative(-1.59f, 0.22f, -3.14f, -0.01f, -4.58f, -0.7f)
                curveToRelative(-0.27f, -0.13f, -0.56f, -0.19f, -0.86f, -0.19f)
                curveToRelative(-0.19f, 0f, -0.38f, 0.03f, -0.56f, 0.08f)
                lineToRelative(-2.31f, 0.68f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.7f, -2.39f)
                curveToRelative(0.13f, -0.45f, 0.07f, -0.92f, -0.14f, -1.35f)
                arcTo(7.983f, 7.983f, 0f, false, true, 4f, 12f)
                curveToRelative(0f, -4.41f, 3.59f, -8f, 8f, -8f)
                moveToRelative(0f, -2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                curveToRelative(0f, 1.54f, 0.36f, 2.98f, 0.97f, 4.29f)
                lineToRelative(-1.46f, 4.96f)
                curveToRelative(-0.22f, 0.75f, 0.49f, 1.46f, 1.25f, 1.23f)
                lineToRelative(4.96f, -1.46f)
                curveToRelative(1.66f, 0.79f, 3.56f, 1.15f, 5.58f, 0.89f)
                curveToRelative(4.56f, -0.59f, 8.21f, -4.35f, 8.66f, -8.92f)
                curveTo(22.53f, 7.03f, 17.85f, 2f, 12f, 2f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _MapsUgc!!
    }

@Suppress("ObjectPropertyName")
private var _MapsUgc: ImageVector? = null
