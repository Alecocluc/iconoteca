package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Emoticon: ImageVector
    get() {
        if (_Emoticon != null) {
            return _Emoticon!!
        }
        _Emoticon = ImageVector.Builder(
            name = "Emoticon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 680f)
                quadTo(229f, 680f, 214.5f, 665.5f)
                quadTo(200f, 651f, 200f, 630f)
                quadTo(200f, 610f, 214.5f, 595f)
                quadTo(229f, 580f, 250f, 580f)
                quadTo(270f, 580f, 285f, 595f)
                quadTo(300f, 610f, 300f, 630f)
                quadTo(300f, 651f, 285f, 665.5f)
                quadTo(270f, 680f, 250f, 680f)
                close()
                moveTo(250f, 380f)
                quadTo(229f, 380f, 214.5f, 365.5f)
                quadTo(200f, 351f, 200f, 330f)
                quadTo(200f, 310f, 214.5f, 295f)
                quadTo(229f, 280f, 250f, 280f)
                quadTo(270f, 280f, 285f, 295f)
                quadTo(300f, 310f, 300f, 330f)
                quadTo(300f, 351f, 285f, 365.5f)
                quadTo(270f, 380f, 250f, 380f)
                close()
                moveTo(400f, 510f)
                lineTo(400f, 450f)
                lineTo(560f, 450f)
                lineTo(560f, 510f)
                lineTo(400f, 510f)
                close()
                moveTo(689f, 715f)
                lineTo(640f, 682f)
                quadTo(669f, 637f, 684.5f, 586.5f)
                quadTo(700f, 536f, 700f, 480f)
                quadTo(700f, 413f, 678f, 353f)
                quadTo(656f, 293f, 615f, 245f)
                lineTo(661f, 207f)
                quadTo(707f, 263f, 733.5f, 332.5f)
                quadTo(760f, 402f, 760f, 480f)
                quadTo(760f, 546f, 741f, 605f)
                quadTo(722f, 664f, 689f, 715f)
                close()
            }
        }.build()
        return _Emoticon!!
    }

@Suppress("ObjectPropertyName")
private var _Emoticon: ImageVector? = null
