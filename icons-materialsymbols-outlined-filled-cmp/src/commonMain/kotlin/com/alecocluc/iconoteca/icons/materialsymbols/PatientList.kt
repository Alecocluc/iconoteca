package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PatientList: ImageVector
    get() {
        if (_PatientList != null) {
            return _PatientList!!
        }
        _PatientList = ImageVector.Builder(
            name = "PatientList",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(555.5f, 523.5f)
                quadTo(522f, 490f, 522f, 439f)
                quadTo(522f, 388f, 555.5f, 354.5f)
                quadTo(589f, 321f, 640f, 321f)
                quadTo(691f, 321f, 724.5f, 354.5f)
                quadTo(758f, 388f, 758f, 439f)
                quadTo(758f, 490f, 724.5f, 523.5f)
                quadTo(691f, 557f, 640f, 557f)
                quadTo(589f, 557f, 555.5f, 523.5f)
                close()
                moveTo(400f, 800f)
                lineTo(400f, 734f)
                quadTo(400f, 715f, 409f, 698f)
                quadTo(418f, 681f, 433f, 674f)
                quadTo(478f, 642f, 531.5f, 626.5f)
                quadTo(585f, 611f, 640f, 611f)
                quadTo(695f, 611f, 748f, 628f)
                quadTo(801f, 645f, 847f, 674f)
                quadTo(861f, 684f, 870.5f, 699.5f)
                quadTo(880f, 715f, 880f, 734f)
                lineTo(880f, 800f)
                lineTo(400f, 800f)
                close()
                moveTo(120f, 550f)
                lineTo(120f, 490f)
                lineTo(426f, 490f)
                lineTo(426f, 550f)
                lineTo(120f, 550f)
                close()
                moveTo(120f, 220f)
                lineTo(120f, 160f)
                lineTo(593f, 160f)
                lineTo(593f, 220f)
                lineTo(120f, 220f)
                close()
                moveTo(469f, 385f)
                lineTo(120f, 385f)
                lineTo(120f, 325f)
                lineTo(500f, 325f)
                quadTo(489f, 338f, 481.5f, 353f)
                quadTo(474f, 368f, 469f, 385f)
                close()
            }
        }.build()
        return _PatientList!!
    }

@Suppress("ObjectPropertyName")
private var _PatientList: ImageVector? = null
