package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Stroller: ImageVector
    get() {
        if (_Stroller != null) {
            return _Stroller!!
        }
        _Stroller = ImageVector.Builder(
            name = "Stroller",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 20f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                close()
                moveTo(6f, 18f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(8.3f, -13.9f)
                curveTo(13.03f, 3.4f, 11.56f, 3f, 10f, 3f)
                curveToRelative(-1.51f, 0f, -2.93f, 0.38f, -4.17f, 1.03f)
                curveToRelative(-0.59f, 0.31f, -0.68f, 1.12f, -0.22f, 1.58f)
                lineTo(9.6f, 9.6f)
                lineToRelative(4.7f, -5.5f)
                close()
                moveToRelative(7.64f, 1.73f)
                curveTo(21.65f, 4.22f, 20.3f, 3f, 18.65f, 3f)
                curveToRelative(-1.66f, 0f, -2.54f, 1.27f, -3.18f, 2.03f)
                lineTo(6.71f, 15.31f)
                curveToRelative(-0.55f, 0.65f, -0.09f, 1.65f, 0.76f, 1.65f)
                horizontalLineTo(15f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6.27f)
                curveToRelative(0.58f, -0.68f, 0.97f, -1.27f, 1.65f, -1.27f)
                curveToRelative(0.68f, 0f, 1.22f, 0.52f, 1.33f, 1.21f)
                curveToRelative(0.1f, 0.45f, 0.5f, 0.79f, 0.98f, 0.79f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                curveToRelative(0f, -0.06f, -0.01f, -0.11f, -0.02f, -0.17f)
                close()
            }
        }.build()
        return _Stroller!!
    }

@Suppress("ObjectPropertyName")
private var _Stroller: ImageVector? = null
