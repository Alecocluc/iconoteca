package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Swipe: ImageVector
    get() {
        if (_Swipe != null) {
            return _Swipe!!
        }
        _Swipe = ImageVector.Builder(
            name = "Swipe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.13f, 3.87f)
                curveTo(18.69f, 2.17f, 15.6f, 1f, 12f, 1f)
                reflectiveCurveTo(5.31f, 2.17f, 3.87f, 3.87f)
                lineTo(2f, 2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                lineTo(4.93f, 4.93f)
                curveToRelative(1f, -1.29f, 3.7f, -2.43f, 7.07f, -2.43f)
                reflectiveCurveToRelative(6.07f, 1.14f, 7.07f, 2.43f)
                lineTo(17f, 7f)
                horizontalLineToRelative(5f)
                verticalLineTo(2f)
                lineToRelative(-1.87f, 1.87f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 13.68f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(10.61f)
                lineToRelative(-4.17f, -0.89f)
                lineToRelative(3.7f, 3.78f)
                horizontalLineToRelative(6.55f)
                lineToRelative(0.92f, -5.44f)
                lineToRelative(-4.24f, -1.89f)
                horizontalLineTo(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.89f, 13.77f)
                lineToRelative(-3.8f, -1.67f)
                curveToRelative(-0.13f, -0.06f, -0.28f, -0.1f, -0.44f, -0.1f)
                horizontalLineTo(14f)
                verticalLineTo(7.63f)
                curveToRelative(0f, -1.32f, -0.96f, -2.5f, -2.27f, -2.62f)
                arcTo(2.508f, 2.508f, 0f, false, false, 9f, 7.5f)
                verticalLineToRelative(8.15f)
                lineToRelative(-1.87f, -0.4f)
                curveToRelative(-0.19f, -0.03f, -1.02f, -0.15f, -1.73f, 0.56f)
                lineTo(4f, 17.22f)
                lineToRelative(5.12f, 5.19f)
                curveToRelative(0.37f, 0.38f, 0.88f, 0.59f, 1.41f, 0.59f)
                horizontalLineToRelative(6.55f)
                curveToRelative(0.98f, 0f, 1.81f, -0.7f, 1.97f, -1.67f)
                lineToRelative(0.92f, -5.44f)
                arcToRelative(2f, 2f, 0f, false, false, -1.08f, -2.12f)
                close()
                moveTo(17.08f, 21f)
                horizontalLineToRelative(-6.55f)
                lineToRelative(-3.7f, -3.78f)
                lineToRelative(4.17f, 0.89f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6.18f)
                horizontalLineToRelative(1.76f)
                lineTo(18f, 15.56f)
                lineTo(17.08f, 21f)
                close()
            }
        }.build()
        return _Swipe!!
    }

@Suppress("ObjectPropertyName")
private var _Swipe: ImageVector? = null
