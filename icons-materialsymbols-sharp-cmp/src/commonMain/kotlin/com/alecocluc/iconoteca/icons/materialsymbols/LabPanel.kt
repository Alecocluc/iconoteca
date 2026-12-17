package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LabPanel: ImageVector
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
                moveTo(40f, 840f)
                lineTo(40f, 480f)
                lineTo(120f, 480f)
                lineTo(120f, 317f)
                lineTo(80f, 317f)
                lineTo(80f, 120f)
                lineTo(440f, 120f)
                lineTo(440f, 317f)
                lineTo(400f, 317f)
                lineTo(400f, 480f)
                lineTo(560f, 480f)
                lineTo(560f, 317f)
                lineTo(520f, 317f)
                lineTo(520f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 317f)
                lineTo(840f, 317f)
                lineTo(840f, 480f)
                lineTo(920f, 480f)
                lineTo(920f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(580f, 260f)
                lineTo(820f, 260f)
                lineTo(820f, 180f)
                lineTo(580f, 180f)
                lineTo(580f, 260f)
                close()
                moveTo(140f, 260f)
                lineTo(380f, 260f)
                lineTo(380f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 260f)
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
                moveTo(100f, 780f)
                lineTo(860f, 780f)
                lineTo(860f, 540f)
                lineTo(100f, 540f)
                lineTo(100f, 780f)
                close()
                moveTo(140f, 260f)
                lineTo(140f, 180f)
                lineTo(140f, 260f)
                close()
                moveTo(580f, 260f)
                lineTo(580f, 180f)
                lineTo(580f, 260f)
                close()
                moveTo(100f, 780f)
                lineTo(100f, 540f)
                lineTo(100f, 780f)
                close()
            }
        }.build()
        return _LabPanel!!
    }

@Suppress("ObjectPropertyName")
private var _LabPanel: ImageVector? = null
