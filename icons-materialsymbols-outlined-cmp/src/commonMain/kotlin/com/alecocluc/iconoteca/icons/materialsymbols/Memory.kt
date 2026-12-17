package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Memory: ImageVector
    get() {
        if (_Memory != null) {
            return _Memory!!
        }
        _Memory = ImageVector.Builder(
            name = "Memory",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(377f, 583f)
                lineTo(377f, 378f)
                lineTo(582f, 378f)
                lineTo(582f, 583f)
                lineTo(377f, 583f)
                close()
                moveTo(437f, 523f)
                lineTo(522f, 523f)
                lineTo(522f, 438f)
                lineTo(437f, 438f)
                lineTo(437f, 523f)
                close()
                moveTo(360f, 840f)
                lineTo(360f, 760f)
                lineTo(260f, 760f)
                quadTo(236f, 760f, 218f, 742f)
                quadTo(200f, 724f, 200f, 700f)
                lineTo(200f, 600f)
                lineTo(120f, 600f)
                lineTo(120f, 540f)
                lineTo(200f, 540f)
                lineTo(200f, 416f)
                lineTo(120f, 416f)
                lineTo(120f, 356f)
                lineTo(200f, 356f)
                lineTo(200f, 256f)
                quadTo(200f, 232f, 218f, 214f)
                quadTo(236f, 196f, 260f, 196f)
                lineTo(360f, 196f)
                lineTo(360f, 120f)
                lineTo(420f, 120f)
                lineTo(420f, 196f)
                lineTo(544f, 196f)
                lineTo(544f, 120f)
                lineTo(604f, 120f)
                lineTo(604f, 196f)
                lineTo(704f, 196f)
                quadTo(728f, 196f, 746f, 214f)
                quadTo(764f, 232f, 764f, 256f)
                lineTo(764f, 356f)
                lineTo(840f, 356f)
                lineTo(840f, 416f)
                lineTo(764f, 416f)
                lineTo(764f, 540f)
                lineTo(840f, 540f)
                lineTo(840f, 600f)
                lineTo(764f, 600f)
                lineTo(764f, 700f)
                quadTo(764f, 724f, 746f, 742f)
                quadTo(728f, 760f, 704f, 760f)
                lineTo(604f, 760f)
                lineTo(604f, 840f)
                lineTo(544f, 840f)
                lineTo(544f, 760f)
                lineTo(420f, 760f)
                lineTo(420f, 840f)
                lineTo(360f, 840f)
                close()
                moveTo(704f, 700f)
                lineTo(704f, 256f)
                lineTo(260f, 256f)
                lineTo(260f, 700f)
                lineTo(704f, 700f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Memory!!
    }

@Suppress("ObjectPropertyName")
private var _Memory: ImageVector? = null
