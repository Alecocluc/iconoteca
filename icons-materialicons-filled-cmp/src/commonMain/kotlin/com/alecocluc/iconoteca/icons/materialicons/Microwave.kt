package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Microwave: ImageVector
    get() {
        if (_Microwave != null) {
            return _Microwave!!
        }
        _Microwave = ImageVector.Builder(
            name = "Microwave",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.8f, 10.61f)
                lineTo(5.37f, 9.19f)
                curveTo(5.73f, 8.79f, 6.59f, 8f, 7.75f, 8f)
                curveToRelative(0.8f, 0f, 1.39f, 0.39f, 1.81f, 0.67f)
                curveToRelative(0.31f, 0.21f, 0.51f, 0.33f, 0.69f, 0.33f)
                curveToRelative(0.37f, 0f, 0.8f, -0.41f, 0.95f, -0.61f)
                lineToRelative(1.42f, 1.42f)
                curveToRelative(-0.36f, 0.4f, -1.22f, 1.19f, -2.37f, 1.19f)
                curveToRelative(-0.79f, 0f, -1.37f, -0.38f, -1.79f, -0.66f)
                curveToRelative(-0.33f, -0.22f, -0.52f, -0.34f, -0.71f, -0.34f)
                curveToRelative(-0.37f, 0f, -0.8f, 0.41f, -0.95f, 0.61f)
                close()
                moveTo(7.75f, 15f)
                curveToRelative(0.19f, 0f, 0.38f, 0.12f, 0.71f, 0.34f)
                curveToRelative(0.42f, 0.28f, 1f, 0.66f, 1.79f, 0.66f)
                curveToRelative(1.16f, 0f, 2.01f, -0.79f, 2.37f, -1.19f)
                lineToRelative(-1.42f, -1.42f)
                curveToRelative(-0.15f, 0.2f, -0.59f, 0.61f, -0.95f, 0.61f)
                curveToRelative(-0.18f, 0f, -0.38f, -0.12f, -0.69f, -0.33f)
                curveToRelative(-0.42f, -0.28f, -1.01f, -0.67f, -1.81f, -0.67f)
                curveToRelative(-1.16f, 0f, -2.02f, 0.79f, -2.38f, 1.19f)
                lineToRelative(1.42f, 1.42f)
                curveToRelative(0.16f, -0.2f, 0.59f, -0.61f, 0.96f, -0.61f)
                close()
                moveTo(22f, 6f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                close()
                moveToRelative(-8f, 0f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(10f)
                verticalLineTo(6f)
                close()
                moveToRelative(5f, 10f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(0f, -4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _Microwave!!
    }

@Suppress("ObjectPropertyName")
private var _Microwave: ImageVector? = null
