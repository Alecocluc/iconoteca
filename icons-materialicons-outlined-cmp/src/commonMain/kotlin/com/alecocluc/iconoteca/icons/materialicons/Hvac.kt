package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Hvac: ImageVector
    get() {
        if (_Hvac != null) {
            return _Hvac!!
        }
        _Hvac = ImageVector.Builder(
            name = "Hvac",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 18f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                reflectiveCurveToRelative(-6f, 2.69f, -6f, 6f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                close()
                moveToRelative(3.44f, -8f)
                curveToRelative(0.26f, 0.45f, 0.44f, 0.96f, 0.51f, 1.5f)
                horizontalLineToRelative(-7.9f)
                curveToRelative(0.07f, -0.54f, 0.24f, -1.05f, 0.51f, -1.5f)
                horizontalLineToRelative(6.88f)
                close()
                moveToRelative(0.51f, 2.5f)
                curveToRelative(-0.07f, 0.54f, -0.24f, 1.05f, -0.51f, 1.5f)
                horizontalLineTo(8.56f)
                curveToRelative(-0.26f, -0.45f, -0.44f, -0.96f, -0.51f, -1.5f)
                horizontalLineToRelative(7.9f)
                close()
                moveTo(9.38f, 15f)
                horizontalLineToRelative(5.24f)
                curveToRelative(-0.7f, 0.61f, -1.61f, 1f, -2.62f, 1f)
                reflectiveCurveToRelative(-1.91f, -0.39f, -2.62f, -1f)
                close()
                moveToRelative(5.24f, -6f)
                horizontalLineTo(9.38f)
                curveToRelative(0.7f, -0.61f, 1.61f, -1f, 2.62f, -1f)
                reflectiveCurveToRelative(1.91f, 0.39f, 2.62f, 1f)
                close()
            }
        }.build()
        return _Hvac!!
    }

@Suppress("ObjectPropertyName")
private var _Hvac: ImageVector? = null
