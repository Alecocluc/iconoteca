package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Stroller: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 5f)
                curveToRelative(0.29f, 0f, 0.58f, 0.02f, 0.86f, 0.05f)
                lineTo(9.49f, 6.66f)
                lineToRelative(-1.4f, -1.4f)
                curveTo(8.71f, 5.09f, 9.35f, 5f, 10f, 5f)
                moveToRelative(5f, 3.66f)
                verticalLineTo(15f)
                horizontalLineTo(9.6f)
                lineTo(15f, 8.66f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5f)
                curveToRelative(0.29f, 0f, 0.58f, 0.02f, 0.86f, 0.05f)
                lineTo(9.49f, 6.66f)
                lineToRelative(-1.4f, -1.4f)
                curveTo(8.71f, 5.09f, 9.35f, 5f, 10f, 5f)
                moveToRelative(5f, 3.66f)
                verticalLineTo(15f)
                horizontalLineTo(9.6f)
                lineTo(15f, 8.66f)
                moveTo(18.65f, 3f)
                curveToRelative(-1.66f, 0f, -2.54f, 1.27f, -3.18f, 2.03f)
                lineToRelative(-8.8f, 10.32f)
                curveTo(6.12f, 16f, 6.58f, 17f, 7.43f, 17f)
                horizontalLineTo(15f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6.27f)
                curveToRelative(0.58f, -0.68f, 0.97f, -1.27f, 1.65f, -1.27f)
                curveToRelative(0.77f, 0f, 1.35f, 0.66f, 1.35f, 1.48f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.52f)
                curveTo(22f, 4.56f, 20.52f, 3f, 18.65f, 3f)
                close()
                moveTo(10f, 3f)
                curveToRelative(-1.97f, 0f, -3.79f, 0.64f, -5.28f, 1.72f)
                lineToRelative(4.89f, 4.89f)
                lineToRelative(4.7f, -5.51f)
                curveTo(13.03f, 3.4f, 11.56f, 3f, 10f, 3f)
                close()
                moveToRelative(6f, 15f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveTo(6f, 18f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _Stroller!!
    }

@Suppress("ObjectPropertyName")
private var _Stroller: ImageVector? = null
