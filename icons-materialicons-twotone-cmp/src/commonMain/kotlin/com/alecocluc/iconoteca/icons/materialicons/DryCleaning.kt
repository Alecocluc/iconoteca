package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DryCleaning: ImageVector
    get() {
        if (_DryCleaning != null) {
            return _DryCleaning!!
        }
        _DryCleaning = ImageVector.Builder(
            name = "DryCleaning",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 15f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.56f, 11.36f)
                lineTo(13f, 8.44f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -1.84f, -1.66f, -3.3f, -3.56f, -2.95f)
                curveToRelative(-1.18f, 0.22f, -2.15f, 1.17f, -2.38f, 2.35f)
                curveToRelative(-0.3f, 1.56f, 0.6f, 2.94f, 1.94f, 3.42f)
                verticalLineToRelative(0.63f)
                lineToRelative(-6.56f, 2.92f)
                curveToRelative(-0.88f, 0.38f, -1.44f, 1.25f, -1.44f, 2.2f)
                verticalLineToRelative(0.01f)
                curveTo(3f, 14.92f, 4.08f, 16f, 5.42f, 16f)
                horizontalLineTo(7f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(1.58f)
                curveToRelative(1.34f, 0f, 2.42f, -1.08f, 2.42f, -2.42f)
                verticalLineToRelative(-0.01f)
                curveToRelative(0f, -0.95f, -0.56f, -1.82f, -1.44f, -2.21f)
                close()
                moveTo(15f, 20f)
                horizontalLineTo(9f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(3.58f, -6f)
                horizontalLineTo(17f)
                verticalLineToRelative(-1f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineTo(5.42f)
                curveToRelative(-0.46f, 0f, -0.58f, -0.65f, -0.17f, -0.81f)
                lineToRelative(6.75f, -3f)
                lineToRelative(6.75f, 3f)
                curveToRelative(0.42f, 0.19f, 0.28f, 0.81f, -0.17f, 0.81f)
                close()
            }
        }.build()
        return _DryCleaning!!
    }

@Suppress("ObjectPropertyName")
private var _DryCleaning: ImageVector? = null
