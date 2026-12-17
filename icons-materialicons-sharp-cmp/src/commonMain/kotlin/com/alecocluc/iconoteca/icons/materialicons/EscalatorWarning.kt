package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.EscalatorWarning: ImageVector
    get() {
        if (_EscalatorWarning != null) {
            return _EscalatorWarning!!
        }
        _EscalatorWarning = ImageVector.Builder(
            name = "EscalatorWarning",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(9f, 7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f)
                reflectiveCurveTo(17.83f, 8f, 17f, 8f)
                reflectiveCurveToRelative(-1.5f, 0.67f, -1.5f, 1.5f)
                close()
                moveToRelative(-1.29f, 3.36f)
                lineToRelative(-0.92f, 1.32f)
                lineTo(9.72f, 8f)
                curveToRelative(-0.35f, -0.62f, -1.01f, -1f, -1.73f, -1f)
                horizontalLineTo(3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(5f)
                verticalLineTo(11.61f)
                lineTo(12.03f, 16f)
                horizontalLineToRelative(2.2f)
                lineToRelative(0.77f, -1.1f)
                verticalLineTo(22f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-4.15f)
                curveToRelative(-0.66f, 0f, -1.27f, 0.32f, -1.64f, 0.86f)
                close()
            }
        }.build()
        return _EscalatorWarning!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorWarning: ImageVector? = null
