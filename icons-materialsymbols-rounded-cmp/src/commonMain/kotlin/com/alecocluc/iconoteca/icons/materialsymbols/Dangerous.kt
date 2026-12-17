package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Dangerous: ImageVector
    get() {
        if (_Dangerous != null) {
            return _Dangerous!!
        }
        _Dangerous = ImageVector.Builder(
            name = "Dangerous",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(355f, 840f)
                quadTo(343f, 840f, 331.5f, 835f)
                quadTo(320f, 830f, 312f, 822f)
                lineTo(138f, 648f)
                quadTo(130f, 640f, 125f, 628.5f)
                quadTo(120f, 617f, 120f, 605f)
                lineTo(120f, 355f)
                quadTo(120f, 343f, 125f, 331.5f)
                quadTo(130f, 320f, 138f, 312f)
                lineTo(312f, 138f)
                quadTo(320f, 130f, 331.5f, 125f)
                quadTo(343f, 120f, 355f, 120f)
                lineTo(605f, 120f)
                quadTo(617f, 120f, 628.5f, 125f)
                quadTo(640f, 130f, 648f, 138f)
                lineTo(822f, 312f)
                quadTo(830f, 320f, 835f, 331.5f)
                quadTo(840f, 343f, 840f, 355f)
                lineTo(840f, 605f)
                quadTo(840f, 617f, 835f, 628.5f)
                quadTo(830f, 640f, 822f, 648f)
                lineTo(648f, 822f)
                quadTo(640f, 830f, 628.5f, 835f)
                quadTo(617f, 840f, 605f, 840f)
                lineTo(355f, 840f)
                close()
                moveTo(355f, 780f)
                lineTo(605f, 780f)
                lineTo(780f, 605f)
                lineTo(780f, 355f)
                lineTo(605f, 180f)
                lineTo(355f, 180f)
                lineTo(180f, 355f)
                lineTo(180f, 605f)
                lineTo(355f, 780f)
                close()
                moveTo(480f, 522f)
                lineTo(582f, 624f)
                quadTo(591f, 633f, 603f, 633f)
                quadTo(615f, 633f, 624f, 624f)
                quadTo(633f, 615f, 633f, 603f)
                quadTo(633f, 591f, 624f, 582f)
                lineTo(522f, 480f)
                lineTo(624f, 378f)
                quadTo(633f, 369f, 633f, 357f)
                quadTo(633f, 345f, 624f, 336f)
                quadTo(615f, 327f, 603f, 327f)
                quadTo(591f, 327f, 582f, 336f)
                lineTo(480f, 438f)
                lineTo(378f, 336f)
                quadTo(369f, 327f, 357f, 327f)
                quadTo(345f, 327f, 336f, 336f)
                quadTo(327f, 345f, 327f, 357f)
                quadTo(327f, 369f, 336f, 378f)
                lineTo(438f, 480f)
                lineTo(336f, 582f)
                quadTo(327f, 591f, 327f, 603f)
                quadTo(327f, 615f, 336f, 624f)
                quadTo(345f, 633f, 357f, 633f)
                quadTo(369f, 633f, 378f, 624f)
                lineTo(480f, 522f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Dangerous!!
    }

@Suppress("ObjectPropertyName")
private var _Dangerous: ImageVector? = null
