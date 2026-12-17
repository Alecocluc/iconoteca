package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Inventory: ImageVector
    get() {
        if (_Inventory != null) {
            return _Inventory!!
        }
        _Inventory = ImageVector.Builder(
            name = "Inventory",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21f, 11.5f)
                lineToRelative(1.5f, 1.5f)
                lineToRelative(-6.99f, 7f)
                lineTo(11f, 15.5f)
                lineToRelative(1.5f, -1.5f)
                lineToRelative(3.01f, 3f)
                lineTo(21f, 11.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17f, 5f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineTo(5f)
                horizontalLineTo(5f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(6.68f)
                lineToRelative(-3.51f, -3.5f)
                lineToRelative(4.33f, -4.33f)
                lineToRelative(3.01f, 3f)
                lineToRelative(3.49f, -3.5f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 19f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(10f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5.67f)
                lineToRelative(2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-4.18f)
                curveTo(14.4f, 1.84f, 13.3f, 1f, 12f, 1f)
                reflectiveCurveToRelative(-2.4f, 0.84f, -2.82f, 2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8.68f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(7f, -16f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
            }
        }.build()
        return _Inventory!!
    }

@Suppress("ObjectPropertyName")
private var _Inventory: ImageVector? = null
