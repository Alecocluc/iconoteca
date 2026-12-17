package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Scale: ImageVector
    get() {
        if (_Scale != null) {
            return _Scale!!
        }
        _Scale = ImageVector.Builder(
            name = "Scale",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 11f)
                verticalLineTo(8f)
                curveToRelative(4.56f, -0.58f, 8f, -3.1f, 8f, -6f)
                horizontalLineTo(2f)
                curveToRelative(0f, 2.9f, 3.44f, 5.42f, 8f, 6f)
                verticalLineToRelative(3f)
                curveToRelative(-3.68f, 0.73f, -8f, 3.61f, -8f, 11f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4.13f)
                curveToRelative(0.93f, -6.83f, 6.65f, -7.2f, 7.87f, -7.2f)
                reflectiveCurveToRelative(6.94f, 0.37f, 7.87f, 7.2f)
                horizontalLineTo(16f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, -7.39f, -4.32f, -10.27f, -8f, -11f)
                close()
                moveToRelative(-2f, 11f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                curveToRelative(0f, -0.55f, 0.22f, -1.05f, 0.59f, -1.41f)
                curveTo(11.39f, 17.79f, 16f, 16f, 16f, 16f)
                reflectiveCurveToRelative(-1.79f, 4.61f, -2.59f, 5.41f)
                curveToRelative(-0.36f, 0.37f, -0.86f, 0.59f, -1.41f, 0.59f)
                close()
            }
        }.build()
        return _Scale!!
    }

@Suppress("ObjectPropertyName")
private var _Scale: ImageVector? = null
