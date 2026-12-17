package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SetMeal: ImageVector
    get() {
        if (_SetMeal != null) {
            return _SetMeal!!
        }
        _SetMeal = ImageVector.Builder(
            name = "SetMeal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(21f, 13f)
                horizontalLineTo(3f)
                verticalLineTo(4f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(-1f, -7f)
                curveToRelative(-1.68f, 0f, -3.04f, 0.98f, -3.21f, 2.23f)
                curveToRelative(-0.64f, -0.73f, -2.73f, -2.73f, -6.54f, -2.73f)
                curveToRelative(-4.67f, 0f, -6.75f, 3f, -6.75f, 3f)
                reflectiveCurveToRelative(2.08f, 3f, 6.75f, 3f)
                curveToRelative(3.81f, 0f, 5.9f, -2f, 6.54f, -2.73f)
                curveTo(16.96f, 10.02f, 18.32f, 11f, 20f, 11f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.05f, 17.56f)
                lineToRelative(-17.97f, 0.94f)
                lineTo(3f, 17f)
                lineToRelative(17.98f, -0.94f)
                lineToRelative(0.07f, 1.5f)
                close()
                moveTo(21f, 19.48f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(23f, 13f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                close()
                moveToRelative(-2f, 0f)
                horizontalLineTo(3f)
                verticalLineTo(4f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(-1f, -7f)
                curveToRelative(-1.68f, 0f, -3.04f, 0.98f, -3.21f, 2.23f)
                curveToRelative(-0.64f, -0.73f, -2.73f, -2.73f, -6.54f, -2.73f)
                curveToRelative(-4.67f, 0f, -6.75f, 3f, -6.75f, 3f)
                reflectiveCurveToRelative(2.08f, 3f, 6.75f, 3f)
                curveToRelative(3.81f, 0f, 5.9f, -2f, 6.54f, -2.73f)
                curveTo(16.96f, 10.02f, 18.32f, 11f, 20f, 11f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _SetMeal!!
    }

@Suppress("ObjectPropertyName")
private var _SetMeal: ImageVector? = null
