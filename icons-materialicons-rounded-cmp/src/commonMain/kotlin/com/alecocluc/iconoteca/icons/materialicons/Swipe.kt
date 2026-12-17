package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Swipe: ImageVector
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
                moveToRelative(21.15f, 2.85f)
                lineToRelative(-1.02f, 1.02f)
                curveTo(18.69f, 2.17f, 15.6f, 1f, 12f, 1f)
                reflectiveCurveTo(5.31f, 2.17f, 3.87f, 3.87f)
                lineTo(2.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.36f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.29f)
                curveToRelative(0.45f, 0f, 0.67f, -0.54f, 0.35f, -0.85f)
                lineTo(4.93f, 4.93f)
                curveToRelative(1f, -1.29f, 3.7f, -2.43f, 7.07f, -2.43f)
                reflectiveCurveToRelative(6.07f, 1.14f, 7.07f, 2.43f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0.85f)
                horizontalLineToRelative(3.29f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineTo(3.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, -0.36f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 12.71f)
                curveToRelative(-0.28f, -0.14f, -0.58f, -0.21f, -0.89f, -0.21f)
                horizontalLineTo(13f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                reflectiveCurveTo(10f, 5.67f, 10f, 6.5f)
                verticalLineToRelative(10.74f)
                lineToRelative(-3.44f, -0.72f)
                arcToRelative(1.12f, 1.12f, 0f, false, false, -1.02f, 1.89f)
                lineToRelative(4.01f, 4.01f)
                curveToRelative(0.37f, 0.37f, 0.88f, 0.58f, 1.41f, 0.58f)
                horizontalLineToRelative(6.41f)
                curveToRelative(1f, 0f, 1.84f, -0.73f, 1.98f, -1.72f)
                lineToRelative(0.63f, -4.46f)
                curveToRelative(0.12f, -0.85f, -0.32f, -1.69f, -1.09f, -2.07f)
                lineToRelative(-4.39f, -2.04f)
                close()
            }
        }.build()
        return _Swipe!!
    }

@Suppress("ObjectPropertyName")
private var _Swipe: ImageVector? = null
