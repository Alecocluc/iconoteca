package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BatteryThreeQuarters: ImageVector
    get() {
        if (_BatteryThreeQuarters != null) {
            return _BatteryThreeQuarters!!
        }
        _BatteryThreeQuarters = ImageVector.Builder(
            name = "BatteryThreeQuarters",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(528f, 128f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-416f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(416f, 0f)
                close()
                moveTo(112f, 64f)
                curveToRelative(-44.2f, 0f, -80f, 35.8f, -80f, 80f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                lineToRelative(416f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                lineToRelative(0f, -48f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                lineTo(112f, 64f)
                close()
                moveToRelative(56f, 112f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(224f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-224f, 0f)
                close()
            }
        }.build()
        return _BatteryThreeQuarters!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryThreeQuarters: ImageVector? = null
