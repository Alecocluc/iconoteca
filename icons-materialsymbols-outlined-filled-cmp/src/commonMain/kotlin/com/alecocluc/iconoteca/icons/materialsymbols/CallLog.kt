package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CallLog: ImageVector
    get() {
        if (_CallLog != null) {
            return _CallLog!!
        }
        _CallLog = ImageVector.Builder(
            name = "CallLog",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 140f)
                lineTo(500f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(500f, 140f)
                close()
                moveTo(500f, 280f)
                lineTo(500f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 280f)
                lineTo(500f, 280f)
                close()
                moveTo(500f, 420f)
                lineTo(500f, 360f)
                lineTo(880f, 360f)
                lineTo(880f, 420f)
                lineTo(500f, 420f)
                close()
                moveTo(755f, 880f)
                quadTo(639f, 880f, 518.5f, 824f)
                quadTo(398f, 768f, 295f, 665f)
                quadTo(192f, 562f, 136f, 441.5f)
                quadTo(80f, 321f, 80f, 205f)
                quadTo(80f, 186f, 93f, 173f)
                quadTo(106f, 160f, 125f, 160f)
                lineTo(265f, 160f)
                quadTo(279f, 160f, 289f, 170f)
                quadTo(299f, 180f, 303f, 195f)
                lineTo(330f, 321f)
                quadTo(332f, 335f, 329.5f, 346.5f)
                quadTo(327f, 358f, 319f, 366f)
                lineTo(219f, 467f)
                quadTo(245f, 511f, 274f, 549f)
                quadTo(303f, 587f, 338f, 621f)
                quadTo(375f, 659f, 416f, 690.5f)
                quadTo(457f, 722f, 502f, 746f)
                lineTo(597f, 648f)
                quadTo(607f, 637f, 620f, 633f)
                quadTo(633f, 629f, 646f, 631f)
                lineTo(765f, 657f)
                quadTo(780f, 661f, 790f, 673f)
                quadTo(800f, 685f, 800f, 700f)
                lineTo(800f, 835f)
                quadTo(800f, 854f, 787f, 867f)
                quadTo(774f, 880f, 755f, 880f)
                close()
            }
        }.build()
        return _CallLog!!
    }

@Suppress("ObjectPropertyName")
private var _CallLog: ImageVector? = null
