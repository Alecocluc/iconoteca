package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RampLeft: ImageVector
    get() {
        if (_RampLeft != null) {
            return _RampLeft!!
        }
        _RampLeft = ImageVector.Builder(
            name = "RampLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(452f, 840f)
                lineTo(452f, 234f)
                lineTo(362f, 324f)
                lineTo(320f, 282f)
                lineTo(482f, 120f)
                lineTo(644f, 282f)
                lineTo(602f, 324f)
                lineTo(512f, 234f)
                lineTo(512f, 380f)
                quadTo(512f, 431f, 526.5f, 472.5f)
                quadTo(541f, 514f, 571f, 551.5f)
                quadTo(601f, 589f, 646.5f, 624.5f)
                quadTo(692f, 660f, 754f, 697f)
                lineTo(712f, 739f)
                quadTo(648f, 705f, 596.5f, 661.5f)
                quadTo(545f, 618f, 512f, 573f)
                lineTo(512f, 840f)
                lineTo(452f, 840f)
                close()
            }
        }.build()
        return _RampLeft!!
    }

@Suppress("ObjectPropertyName")
private var _RampLeft: ImageVector? = null
