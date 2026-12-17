package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Luggage: ImageVector
    get() {
        if (_Luggage != null) {
            return _Luggage!!
        }
        _Luggage = ImageVector.Builder(
            name = "Luggage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 6f)
                horizontalLineToRelative(-4f)
                verticalLineTo(2f)
                horizontalLineTo(9f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                close()
                moveTo(9.5f, 18f)
                horizontalLineTo(8f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(3.25f, 0f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(0.75f, -12f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                close()
                moveTo(16f, 18f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(9f)
                horizontalLineTo(16f)
                verticalLineToRelative(9f)
                close()
            }
        }.build()
        return _Luggage!!
    }

@Suppress("ObjectPropertyName")
private var _Luggage: ImageVector? = null
