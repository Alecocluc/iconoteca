package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LabPanel: ImageVector
    get() {
        if (_LabPanel != null) {
            return _LabPanel!!
        }
        _LabPanel = ImageVector.Builder(
            name = "LabPanel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 840f)
                quadTo(75f, 840f, 57.5f, 822.5f)
                quadTo(40f, 805f, 40f, 780f)
                lineTo(40f, 540f)
                quadTo(40f, 515f, 57.5f, 497.5f)
                quadTo(75f, 480f, 100f, 480f)
                lineTo(120f, 480f)
                lineTo(120f, 317f)
                quadTo(103f, 311f, 91.5f, 295.5f)
                quadTo(80f, 280f, 80f, 260f)
                lineTo(80f, 180f)
                quadTo(80f, 155f, 97.5f, 137.5f)
                quadTo(115f, 120f, 140f, 120f)
                lineTo(380f, 120f)
                quadTo(405f, 120f, 422.5f, 137.5f)
                quadTo(440f, 155f, 440f, 180f)
                lineTo(440f, 260f)
                quadTo(440f, 280f, 428.5f, 295.5f)
                quadTo(417f, 311f, 400f, 317f)
                lineTo(400f, 480f)
                lineTo(560f, 480f)
                lineTo(560f, 317f)
                quadTo(543f, 311f, 531.5f, 295.5f)
                quadTo(520f, 280f, 520f, 260f)
                lineTo(520f, 180f)
                quadTo(520f, 155f, 537.5f, 137.5f)
                quadTo(555f, 120f, 580f, 120f)
                lineTo(820f, 120f)
                quadTo(845f, 120f, 862.5f, 137.5f)
                quadTo(880f, 155f, 880f, 180f)
                lineTo(880f, 260f)
                quadTo(880f, 280f, 868.5f, 295.5f)
                quadTo(857f, 311f, 840f, 317f)
                lineTo(840f, 480f)
                lineTo(860f, 480f)
                quadTo(885f, 480f, 902.5f, 497.5f)
                quadTo(920f, 515f, 920f, 540f)
                lineTo(920f, 780f)
                quadTo(920f, 805f, 902.5f, 822.5f)
                quadTo(885f, 840f, 860f, 840f)
                lineTo(100f, 840f)
                close()
                moveTo(620f, 480f)
                lineTo(780f, 480f)
                lineTo(780f, 320f)
                lineTo(620f, 320f)
                lineTo(620f, 480f)
                close()
                moveTo(180f, 480f)
                lineTo(340f, 480f)
                lineTo(340f, 320f)
                lineTo(180f, 320f)
                lineTo(180f, 480f)
                close()
            }
        }.build()
        return _LabPanel!!
    }

@Suppress("ObjectPropertyName")
private var _LabPanel: ImageVector? = null
