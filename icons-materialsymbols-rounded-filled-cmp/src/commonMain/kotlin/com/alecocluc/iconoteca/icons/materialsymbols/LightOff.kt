package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LightOff: ImageVector
    get() {
        if (_LightOff != null) {
            return _LightOff!!
        }
        _LightOff = ImageVector.Builder(
            name = "LightOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(423.5f, 857f)
                quadTo(401f, 834f, 399f, 799f)
                lineTo(561f, 799f)
                quadTo(559f, 834f, 536.5f, 857f)
                quadTo(514f, 880f, 480f, 880f)
                quadTo(446f, 880f, 423.5f, 857f)
                close()
                moveTo(670f, 592f)
                lineTo(250f, 173f)
                quadTo(291f, 125f, 350.5f, 94f)
                quadTo(410f, 63f, 480f, 63f)
                quadTo(602f, 63f, 691f, 152f)
                quadTo(780f, 241f, 780f, 363f)
                quadTo(780f, 435f, 750.5f, 493f)
                quadTo(721f, 551f, 670f, 592f)
                close()
                moveTo(522f, 616f)
                lineTo(323f, 616f)
                quadTo(255f, 571f, 217.5f, 507.5f)
                quadTo(180f, 444f, 180f, 363f)
                quadTo(180f, 342f, 183f, 322f)
                quadTo(186f, 302f, 191f, 285f)
                lineTo(78f, 172f)
                quadTo(69f, 163f, 69f, 150.5f)
                quadTo(69f, 138f, 78f, 129f)
                quadTo(87f, 120f, 99.5f, 120f)
                quadTo(112f, 120f, 121f, 129f)
                lineTo(832f, 840f)
                quadTo(841f, 849f, 841f, 861f)
                quadTo(841f, 873f, 832f, 882f)
                quadTo(823f, 891f, 810.5f, 891f)
                quadTo(798f, 891f, 789f, 882f)
                lineTo(522f, 616f)
                close()
                moveTo(348f, 737f)
                quadTo(335f, 737f, 326.5f, 728.5f)
                quadTo(318f, 720f, 318f, 707f)
                quadTo(318f, 694f, 326.5f, 685.5f)
                quadTo(335f, 677f, 348f, 677f)
                lineTo(612f, 677f)
                quadTo(625f, 677f, 633.5f, 685.5f)
                quadTo(642f, 694f, 642f, 707f)
                quadTo(642f, 720f, 633.5f, 728.5f)
                quadTo(625f, 737f, 612f, 737f)
                lineTo(348f, 737f)
                close()
            }
        }.build()
        return _LightOff!!
    }

@Suppress("ObjectPropertyName")
private var _LightOff: ImageVector? = null
