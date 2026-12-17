package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowsSplitUpAndLeft: ImageVector
    get() {
        if (_ArrowsSplitUpAndLeft != null) {
            return _ArrowsSplitUpAndLeft!!
        }
        _ArrowsSplitUpAndLeft = ImageVector.Builder(
            name = "ArrowsSplitUpAndLeft",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(342.6f, -22.6f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-96f, 96f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(41.4f, -41.4f)
                lineToRelative(0f, 195.9f)
                curveToRelative(-18.8f, -10.9f, -40.7f, -17.1f, -64f, -17.1f)
                lineToRelative(-114.7f, 0f)
                lineToRelative(41.4f, -41.4f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(-32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-96f, 96f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(96f, 96f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineTo(109.3f, 320f)
                lineTo(224f, 320f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                curveToRelative(0f, 70.7f, 57.3f, 128f, 128f, 128f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -306.7f)
                lineToRelative(41.4f, 41.4f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-96f, -96f)
                close()
            }
        }.build()
        return _ArrowsSplitUpAndLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsSplitUpAndLeft: ImageVector? = null
