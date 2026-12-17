package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ControllerGen: ImageVector
    get() {
        if (_ControllerGen != null) {
            return _ControllerGen!!
        }
        _ControllerGen = ImageVector.Builder(
            name = "ControllerGen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 710f)
                quadTo(576f, 710f, 643f, 642.5f)
                quadTo(710f, 575f, 710f, 480f)
                quadTo(710f, 384f, 643f, 317f)
                quadTo(576f, 250f, 480f, 250f)
                quadTo(385f, 250f, 317.5f, 317f)
                quadTo(250f, 384f, 250f, 480f)
                quadTo(250f, 575f, 317.5f, 642.5f)
                quadTo(385f, 710f, 480f, 710f)
                close()
                moveTo(480f, 650f)
                quadTo(410f, 650f, 360f, 600f)
                quadTo(310f, 550f, 310f, 480f)
                quadTo(310f, 409f, 360f, 359.5f)
                quadTo(410f, 310f, 480f, 310f)
                quadTo(551f, 310f, 600.5f, 359.5f)
                quadTo(650f, 409f, 650f, 480f)
                quadTo(650f, 550f, 600.5f, 600f)
                quadTo(551f, 650f, 480f, 650f)
                close()
                moveTo(480f, 522f)
                lineTo(578f, 424f)
                lineTo(536f, 382f)
                lineTo(438f, 480f)
                lineTo(480f, 522f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _ControllerGen!!
    }

@Suppress("ObjectPropertyName")
private var _ControllerGen: ImageVector? = null
