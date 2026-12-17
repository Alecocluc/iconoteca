package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.EscalatorWarning: ImageVector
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
                moveToRelative(3f, 2.5f)
                horizontalLineToRelative(-2.84f)
                curveToRelative(-0.58f, 0.01f, -1.14f, 0.32f, -1.45f, 0.86f)
                lineToRelative(-0.92f, 1.32f)
                lineTo(9.72f, 8f)
                arcToRelative(2.02f, 2.02f, 0f, false, false, -1.71f, -1f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-9.39f)
                lineToRelative(2.24f, 3.89f)
                curveToRelative(0.18f, 0.31f, 0.51f, 0.5f, 0.87f, 0.5f)
                horizontalLineToRelative(1.1f)
                curveToRelative(0.33f, 0f, 0.63f, -0.16f, 0.82f, -0.43f)
                lineToRelative(0.47f, -0.67f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.82f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _EscalatorWarning!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorWarning: ImageVector? = null
