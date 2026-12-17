package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Swipe: ImageVector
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
                moveToRelative(18.89f, 14.75f)
                lineToRelative(-4.09f, -2.04f)
                curveToRelative(-0.28f, -0.14f, -0.58f, -0.21f, -0.89f, -0.21f)
                horizontalLineTo(13f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                reflectiveCurveTo(10f, 5.67f, 10f, 6.5f)
                verticalLineToRelative(10.74f)
                lineToRelative(-3.25f, -0.74f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -0.92f, 0.28f)
                lineToRelative(-0.83f, 0.84f)
                lineToRelative(4.54f, 4.79f)
                curveToRelative(0.38f, 0.38f, 1.14f, 0.59f, 1.67f, 0.59f)
                horizontalLineToRelative(6.16f)
                curveToRelative(1f, 0f, 1.84f, -0.73f, 1.98f, -1.72f)
                lineToRelative(0.63f, -4.46f)
                curveToRelative(0.12f, -0.85f, -0.32f, -1.68f, -1.09f, -2.07f)
                close()
            }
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
        }.build()
        return _Swipe!!
    }

@Suppress("ObjectPropertyName")
private var _Swipe: ImageVector? = null
