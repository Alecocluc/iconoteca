package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Elevator: ImageVector
    get() {
        if (_Elevator != null) {
            return _Elevator!!
        }
        _Elevator = ImageVector.Builder(
            name = "Elevator",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 730f)
                lineTo(400f, 730f)
                lineTo(400f, 560f)
                lineTo(440f, 560f)
                lineTo(440f, 450f)
                quadTo(440f, 417f, 416.5f, 393.5f)
                quadTo(393f, 370f, 360f, 370f)
                lineTo(320f, 370f)
                quadTo(287f, 370f, 263.5f, 393.5f)
                quadTo(240f, 417f, 240f, 450f)
                lineTo(240f, 560f)
                lineTo(280f, 560f)
                lineTo(280f, 730f)
                close()
                moveTo(379.5f, 319.5f)
                quadTo(396f, 303f, 396f, 280f)
                quadTo(396f, 257f, 379.5f, 240.5f)
                quadTo(363f, 224f, 340f, 224f)
                quadTo(317f, 224f, 300.5f, 240.5f)
                quadTo(284f, 257f, 284f, 280f)
                quadTo(284f, 303f, 300.5f, 319.5f)
                quadTo(317f, 336f, 340f, 336f)
                quadTo(363f, 336f, 379.5f, 319.5f)
                close()
                moveTo(515f, 430f)
                lineTo(715f, 430f)
                lineTo(615f, 270f)
                lineTo(515f, 430f)
                close()
                moveTo(615f, 690f)
                lineTo(715f, 530f)
                lineTo(515f, 530f)
                lineTo(615f, 690f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 157f, 138f, 138.5f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(803f, 120f, 821.5f, 138.5f)
                quadTo(840f, 157f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 821.5f, 822f)
                quadTo(803f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Elevator!!
    }

@Suppress("ObjectPropertyName")
private var _Elevator: ImageVector? = null
