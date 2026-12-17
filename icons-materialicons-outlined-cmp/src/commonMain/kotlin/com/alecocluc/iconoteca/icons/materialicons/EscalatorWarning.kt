package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.EscalatorWarning: ImageVector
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
                verticalLineToRelative(6f)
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
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.82f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _EscalatorWarning!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorWarning: ImageVector? = null
