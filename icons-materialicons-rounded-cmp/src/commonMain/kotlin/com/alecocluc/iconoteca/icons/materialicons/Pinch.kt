package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Pinch: ImageVector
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
                moveTo(8.2f, 17.43f)
                curveToRelative(0f, -0.65f, 0.6f, -1.13f, 1.24f, -0.99f)
                lineToRelative(3.56f, 0.8f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(0.91f)
                curveToRelative(0.31f, 0f, 0.62f, 0.07f, 0.89f, 0.21f)
                lineToRelative(4.09f, 2.04f)
                curveToRelative(0.77f, 0.38f, 1.21f, 1.22f, 1.09f, 2.07f)
                lineToRelative(-0.63f, 4.46f)
                curveToRelative(-0.14f, 0.99f, -0.99f, 1.72f, -1.98f, 1.72f)
                horizontalLineToRelative(-6.16f)
                curveToRelative(-0.53f, 0f, -1.29f, -0.21f, -1.66f, -0.59f)
                lineToRelative(-4.07f, -4.29f)
                arcToRelative(0.976f, 0.976f, 0f, false, true, -0.28f, -0.69f)
                close()
                moveTo(9.5f, 5.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(6.75f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(1.69f)
                lineTo(2.5f, 8.44f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                reflectiveCurveTo(1f, 6.34f, 1f, 6.75f)
                verticalLineTo(10f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(3.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f)
                horizontalLineTo(3.56f)
                lineTo(9.5f, 3.56f)
                verticalLineToRelative(1.69f)
                close()
            }
        }.build()
        return _Pinch!!
    }

@Suppress("ObjectPropertyName")
private var _Pinch: ImageVector? = null
