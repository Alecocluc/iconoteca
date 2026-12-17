package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DiceD6: ImageVector
    get() {
        if (_DiceD6 != null) {
            return _DiceD6!!
        }
        _DiceD6 = ImageVector.Builder(
            name = "DiceD6",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.4f, 8.3f)
                curveTo(244f, -2.8f, 268f, -2.8f, 287.6f, 8.3f)
                lineToRelative(176f, 99.7f)
                curveToRelative(20f, 11.4f, 32.4f, 32.6f, 32.4f, 55.7f)
                lineToRelative(0f, 197.4f)
                curveToRelative(0f, 23f, -12.4f, 44.3f, -32.4f, 55.7f)
                lineToRelative(-176f, 99.7f)
                curveToRelative(-19.6f, 11.1f, -43.6f, 11.1f, -63.1f, 0f)
                lineToRelative(-176f, -99.7f)
                curveTo(28.4f, 405.5f, 16f, 384.2f, 16f, 361.2f)
                lineToRelative(0f, -197.4f)
                curveToRelative(0f, -23f, 12.4f, -44.3f, 32.4f, -55.7f)
                lineToRelative(176f, -99.7f)
                close()
                moveTo(102.6f, 155.6f)
                curveToRelative(-8.8f, -3.1f, -18.8f, 0.3f, -23.8f, 8.6f)
                reflectiveCurveToRelative(-3.2f, 18.7f, 3.6f, 25f)
                lineToRelative(3.2f, 2.4f)
                lineToRelative(150.2f, 90.2f)
                lineToRelative(0f, 148.7f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                curveToRelative(11f, 0f, 20f, -9f, 20f, -20f)
                lineToRelative(0f, -148.7f)
                lineToRelative(150.3f, -90.2f)
                curveToRelative(9.5f, -5.7f, 12.6f, -18f, 6.9f, -27.4f)
                reflectiveCurveToRelative(-18f, -12.5f, -27.4f, -6.9f)
                lineToRelative(-149.7f, 89.8f)
                lineToRelative(-149.7f, -89.8f)
                lineToRelative(-3.7f, -1.7f)
                close()
            }
        }.build()
        return _DiceD6!!
    }

@Suppress("ObjectPropertyName")
private var _DiceD6: ImageVector? = null
