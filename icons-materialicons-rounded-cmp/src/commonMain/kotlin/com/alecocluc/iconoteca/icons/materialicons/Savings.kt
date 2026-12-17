package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Savings: ImageVector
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
                curveToRelative(0.11f, -0.26f, 0.15f, -0.56f, 0.09f, -0.87f)
                curveToRelative(-0.13f, -0.72f, -0.83f, -1.22f, -1.57f, -1.21f)
                curveToRelative(-1.59f, 0.03f, -3f, 0.81f, -3.9f, 2f)
                horizontalLineToRelative(-5f)
                curveTo(4.46f, 4f, 2f, 6.46f, 2f, 9.5f)
                curveToRelative(0f, 2.25f, 1.37f, 7.48f, 2.08f, 10.04f)
                curveToRelative(0.24f, 0.86f, 1.03f, 1.46f, 1.93f, 1.46f)
                horizontalLineTo(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2.01f)
                curveToRelative(0.88f, 0f, 1.66f, -0.58f, 1.92f, -1.43f)
                lineToRelative(1.25f, -4.16f)
                lineToRelative(2.14f, -0.72f)
                arcToRelative(1f, 1f, 0f, false, false, 0.68f, -0.95f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-1.17f)
                close()
                moveTo(12f, 9f)
                horizontalLineTo(9f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(4f, 2f)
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
