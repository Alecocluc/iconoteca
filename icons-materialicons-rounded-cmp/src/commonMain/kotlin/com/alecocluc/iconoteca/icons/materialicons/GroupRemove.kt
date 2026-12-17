package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.GroupRemove: ImageVector
    get() {
        if (_GroupRemove != null) {
            return _GroupRemove!!
        }
        _GroupRemove = ImageVector.Builder(
            name = "GroupRemove",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                close()
                moveTo(8f, 4f)
                curveTo(5.79f, 4f, 4f, 5.79f, 4f, 8f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                close()
                moveToRelative(0f, 9f)
                curveToRelative(-2.67f, 0f, -8f, 1.34f, -8f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -2.66f, -5.33f, -4f, -8f, -4f)
                close()
                moveToRelative(4.51f, -8.95f)
                curveTo(13.43f, 5.11f, 14f, 6.49f, 14f, 8f)
                reflectiveCurveToRelative(-0.57f, 2.89f, -1.49f, 3.95f)
                curveTo(14.47f, 11.7f, 16f, 10.04f, 16f, 8f)
                reflectiveCurveToRelative(-1.53f, -3.7f, -3.49f, -3.95f)
                close()
                moveToRelative(4.02f, 9.78f)
                curveTo(17.42f, 14.66f, 18f, 15.7f, 18f, 17f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.45f, -1.59f, -2.51f, -3.47f, -3.17f)
                close()
            }
        }.build()
        return _GroupRemove!!
    }

@Suppress("ObjectPropertyName")
private var _GroupRemove: ImageVector? = null
