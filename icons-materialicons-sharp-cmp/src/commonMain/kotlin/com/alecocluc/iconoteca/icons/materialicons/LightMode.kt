package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.LightMode: ImageVector
    get() {
        if (_LightMode != null) {
            return _LightMode!!
        }
        _LightMode = ImageVector.Builder(
            name = "LightMode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(-1f, -6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 18f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(12f, -8f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                close()
                moveTo(5f, 11f)
                horizontalLineTo(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(11.24f, 6.66f)
                lineToRelative(2.47f, 2.47f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-2.47f, -2.47f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(3.87f, 5.28f)
                lineToRelative(2.47f, 2.47f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-2.47f, -2.47f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveToRelative(2.47f, 10.96f)
                lineToRelative(-2.47f, 2.47f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(2.47f, -2.47f)
                lineToRelative(-1.41f, -1.41f)
                close()
                moveTo(18.72f, 3.87f)
                lineToRelative(-2.47f, 2.47f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(2.47f, -2.47f)
                lineToRelative(-1.41f, -1.41f)
                close()
            }
        }.build()
        return _LightMode!!
    }

@Suppress("ObjectPropertyName")
private var _LightMode: ImageVector? = null
