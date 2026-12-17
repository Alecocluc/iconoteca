package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ControllerGen: ImageVector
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
                moveTo(480.5f, 710f)
                quadTo(576f, 710f, 643f, 642.5f)
                quadTo(710f, 575f, 710f, 479.5f)
                quadTo(710f, 384f, 642.92f, 317f)
                quadTo(575.83f, 250f, 480f, 250f)
                quadTo(385f, 250f, 317.5f, 317.08f)
                quadTo(250f, 384.17f, 250f, 480f)
                quadTo(250f, 575f, 317.5f, 642.5f)
                quadTo(385f, 710f, 480.5f, 710f)
                close()
                moveTo(480.5f, 650f)
                quadTo(410f, 650f, 360f, 600.06f)
                quadTo(310f, 550.12f, 310f, 480f)
                quadTo(310f, 409f, 359.94f, 359.5f)
                quadTo(409.88f, 310f, 480f, 310f)
                quadTo(551f, 310f, 600.5f, 359.5f)
                quadTo(650f, 409f, 650f, 479.5f)
                quadTo(650f, 550f, 600.5f, 600f)
                quadTo(551f, 650f, 480.5f, 650f)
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
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _ControllerGen!!
    }

@Suppress("ObjectPropertyName")
private var _ControllerGen: ImageVector? = null
