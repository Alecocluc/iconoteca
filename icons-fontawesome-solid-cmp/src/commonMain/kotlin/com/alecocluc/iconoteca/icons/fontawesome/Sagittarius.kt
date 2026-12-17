package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Sagittarius: ImageVector
    get() {
        if (_Sagittarius != null) {
            return _Sagittarius!!
        }
        _Sagittarius = ImageVector.Builder(
            name = "Sagittarius",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(416f, 32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -82.8f)
                lineToRelative(-146.8f, 146.8f)
                lineToRelative(41.4f, 41.4f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.2f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                lineTo(192f, 333.3f)
                lineTo(54.6f, 470.6f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.2f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.2f)
                lineTo(146.8f, 288f)
                lineTo(105.4f, 246.6f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.2f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.2f, 0f)
                lineTo(192f, 242.8f)
                lineTo(338.8f, 96f)
                lineTo(256f, 96f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(160f, 0f)
                close()
            }
        }.build()
        return _Sagittarius!!
    }

@Suppress("ObjectPropertyName")
private var _Sagittarius: ImageVector? = null
