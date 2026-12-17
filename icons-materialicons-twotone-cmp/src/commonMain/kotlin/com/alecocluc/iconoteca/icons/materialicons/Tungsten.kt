package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Tungsten: ImageVector
    get() {
        if (_Tungsten != null) {
            return _Tungsten!!
        }
        _Tungsten = ImageVector.Builder(
            name = "Tungsten",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13f, 7.1f)
                verticalLineTo(5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.1f)
                curveToRelative(0.32f, -0.06f, 0.66f, -0.1f, 1f, -0.1f)
                reflectiveCurveToRelative(0.68f, 0.04f, 1f, 0.1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-9f, -8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(17f, 0f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-3.106f, 6.801f)
                lineToRelative(1.407f, -1.407f)
                lineToRelative(2.122f, 2.122f)
                lineToRelative(-1.408f, 1.407f)
                close()
                moveToRelative(-11.31f, 0.708f)
                lineToRelative(2.121f, -2.122f)
                lineToRelative(1.408f, 1.407f)
                lineToRelative(-2.122f, 2.122f)
                close()
                moveTo(15f, 8.02f)
                verticalLineTo(3f)
                horizontalLineTo(9f)
                verticalLineToRelative(5.02f)
                curveToRelative(-1.21f, 0.92f, -2f, 2.35f, -2f, 3.98f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                curveToRelative(0f, -1.63f, -0.79f, -3.06f, -2f, -3.98f)
                close()
                moveTo(11f, 5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.1f)
                curveToRelative(-0.32f, -0.06f, -0.66f, -0.1f, -1f, -0.1f)
                reflectiveCurveToRelative(-0.68f, 0.04f, -1f, 0.1f)
                verticalLineTo(5f)
                close()
                moveToRelative(1f, 10f)
                curveToRelative(-1.65f, 0f, -3f, -1.35f, -3f, -3f)
                reflectiveCurveToRelative(1.35f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.35f, 3f, 3f)
                reflectiveCurveToRelative(-1.35f, 3f, -3f, 3f)
                close()
            }
        }.build()
        return _Tungsten!!
    }

@Suppress("ObjectPropertyName")
private var _Tungsten: ImageVector? = null
