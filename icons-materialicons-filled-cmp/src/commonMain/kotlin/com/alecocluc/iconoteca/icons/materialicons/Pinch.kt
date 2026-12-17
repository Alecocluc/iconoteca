package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Pinch: ImageVector
    get() {
        if (_Pinch != null) {
            return _Pinch!!
        }
        _Pinch = ImageVector.Builder(
            name = "Pinch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2.5f)
                verticalLineTo(1f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(9.5f)
                verticalLineTo(3.56f)
                lineTo(3.56f, 9.5f)
                horizontalLineTo(6f)
                verticalLineTo(11f)
                horizontalLineTo(1f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2.44f)
                lineTo(8.44f, 2.5f)
                horizontalLineTo(6f)
                close()
                moveToRelative(16.98f, 14.32f)
                lineToRelative(-0.63f, 4.46f)
                curveToRelative(-0.14f, 0.99f, -0.99f, 1.72f, -1.98f, 1.72f)
                horizontalLineToRelative(-6.16f)
                curveToRelative(-0.53f, 0f, -1.29f, -0.21f, -1.66f, -0.59f)
                lineTo(8f, 17.62f)
                lineToRelative(0.83f, -0.84f)
                curveToRelative(0.24f, -0.24f, 0.58f, -0.35f, 0.92f, -0.28f)
                lineToRelative(3.25f, 0.74f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(0.91f)
                curveToRelative(0.31f, 0f, 0.62f, 0.07f, 0.89f, 0.21f)
                lineToRelative(4.09f, 2.04f)
                curveToRelative(0.77f, 0.39f, 1.21f, 1.22f, 1.09f, 2.07f)
                close()
            }
        }.build()
        return _Pinch!!
    }

@Suppress("ObjectPropertyName")
private var _Pinch: ImageVector? = null
