package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Y: ImageVector
    get() {
        if (_Y != null) {
            return _Y!!
        }
        _Y = ImageVector.Builder(
            name = "Y",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(58f, 45.4f)
                curveTo(47.8f, 31f, 27.8f, 27.7f, 13.4f, 38f)
                reflectiveCurveTo(-4.3f, 68.2f, 6f, 82.6f)
                lineTo(160f, 298.3f)
                lineTo(160f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -149.7f)
                lineToRelative(154f, -215.7f)
                curveToRelative(10.3f, -14.4f, 6.9f, -34.4f, -7.4f, -44.6f)
                reflectiveCurveTo(336.2f, 31f, 326f, 45.4f)
                lineTo(192f, 232.9f)
                lineTo(58f, 45.4f)
                close()
            }
        }.build()
        return _Y!!
    }

@Suppress("ObjectPropertyName")
private var _Y: ImageVector? = null
