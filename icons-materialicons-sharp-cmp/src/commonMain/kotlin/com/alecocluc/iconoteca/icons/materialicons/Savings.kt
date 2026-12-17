package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Savings: ImageVector
    get() {
        if (_Savings != null) {
            return _Savings!!
        }
        _Savings = ImageVector.Builder(
            name = "Savings",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.83f, 7.5f)
                lineToRelative(-2.27f, -2.27f)
                curveToRelative(0.07f, -0.42f, 0.18f, -0.81f, 0.32f, -1.15f)
                curveToRelative(0.23f, -0.56f, 0.56f, -1.06f, 0.97f, -1.5f)
                curveToRelative(-0.7f, -0.37f, -1.5f, -0.58f, -2.35f, -0.58f)
                curveToRelative(-1.64f, 0f, -3.09f, 0.79f, -4f, 2f)
                horizontalLineToRelative(-5f)
                curveTo(4.46f, 4f, 2f, 6.46f, 2f, 9.5f)
                reflectiveCurveTo(4.5f, 21f, 4.5f, 21f)
                horizontalLineTo(10f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5.5f)
                lineToRelative(1.68f, -5.59f)
                lineToRelative(2.82f, -0.94f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-2.17f)
                close()
                moveTo(13f, 9f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(3f, 2f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _Savings!!
    }

@Suppress("ObjectPropertyName")
private var _Savings: ImageVector? = null
