package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Vial: ImageVector
    get() {
        if (_Vial != null) {
            return _Vial!!
        }
        _Vial = ImageVector.Builder(
            name = "Vial",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(342.6f, 9.4f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineTo(306.7f, 64f)
                lineTo(28.1f, 342.6f)
                curveTo(10.1f, 360.6f, 0f, 385f, 0f, 410.5f)
                lineTo(0f, 416f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(5.5f, 0f)
                curveToRelative(25.5f, 0f, 49.9f, -10.1f, 67.9f, -28.1f)
                lineToRelative(278.6f, -278.6f)
                lineToRelative(9.4f, 9.4f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-160f, -160f)
                close()
                moveTo(205.3f, 256f)
                lineToRelative(146.7f, -146.7f)
                lineToRelative(50.7f, 50.7f)
                lineToRelative(-96f, 96f)
                lineToRelative(-101.5f, 0f)
                close()
            }
        }.build()
        return _Vial!!
    }

@Suppress("ObjectPropertyName")
private var _Vial: ImageVector? = null
