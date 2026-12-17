package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.U: ImageVector
    get() {
        if (_U != null) {
            return _U!!
        }
        _U = ImageVector.Builder(
            name = "U",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 70.7f, 57.3f, 128f, 128f, 128f)
                reflectiveCurveToRelative(128f, -57.3f, 128f, -128f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 106f, -86f, 192f, -192f, 192f)
                reflectiveCurveTo(0f, 394f, 0f, 288f)
                lineTo(0f, 64f)
                curveTo(0f, 46.3f, 14.3f, 32f, 32f, 32f)
                close()
            }
        }.build()
        return _U!!
    }

@Suppress("ObjectPropertyName")
private var _U: ImageVector? = null
