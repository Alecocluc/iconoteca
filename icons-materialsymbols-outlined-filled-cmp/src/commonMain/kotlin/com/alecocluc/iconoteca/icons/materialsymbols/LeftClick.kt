package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LeftClick: ImageVector
    get() {
        if (_LeftClick != null) {
            return _LeftClick!!
        }
        _LeftClick = ImageVector.Builder(
            name = "LeftClick",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(468f, 720f)
                quadTo(372f, 715f, 306f, 646f)
                quadTo(240f, 577f, 240f, 480f)
                quadTo(240f, 380f, 310f, 310f)
                quadTo(380f, 240f, 480f, 240f)
                quadTo(577f, 240f, 646f, 306f)
                quadTo(715f, 372f, 720f, 469f)
                lineTo(657f, 449f)
                quadTo(646f, 385f, 597f, 342.5f)
                quadTo(548f, 300f, 480f, 300f)
                quadTo(405f, 300f, 352.5f, 352.5f)
                quadTo(300f, 405f, 300f, 480f)
                quadTo(300f, 547f, 342.5f, 596.5f)
                quadTo(385f, 646f, 449f, 657f)
                lineTo(468f, 720f)
                close()
                moveTo(821f, 900f)
                lineTo(650f, 729f)
                lineTo(600f, 880f)
                lineTo(480f, 480f)
                lineTo(880f, 600f)
                lineTo(729f, 650f)
                lineTo(900f, 821f)
                lineTo(821f, 900f)
                close()
            }
        }.build()
        return _LeftClick!!
    }

@Suppress("ObjectPropertyName")
private var _LeftClick: ImageVector? = null
