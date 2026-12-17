package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RightClick: ImageVector
    get() {
        if (_RightClick != null) {
            return _RightClick!!
        }
        _RightClick = ImageVector.Builder(
            name = "RightClick",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(492f, 720f)
                lineTo(511f, 657f)
                quadTo(575f, 646f, 617.5f, 596.5f)
                quadTo(660f, 547f, 660f, 480f)
                quadTo(660f, 405f, 607.5f, 352.5f)
                quadTo(555f, 300f, 480f, 300f)
                quadTo(412f, 300f, 363f, 342.5f)
                quadTo(314f, 385f, 303f, 449f)
                lineTo(240f, 469f)
                quadTo(245f, 372f, 314f, 306f)
                quadTo(383f, 240f, 480f, 240f)
                quadTo(580f, 240f, 650f, 310f)
                quadTo(720f, 380f, 720f, 480f)
                quadTo(720f, 577f, 654f, 646f)
                quadTo(588f, 715f, 492f, 720f)
                close()
                moveTo(139f, 900f)
                lineTo(60f, 821f)
                lineTo(231f, 650f)
                lineTo(80f, 600f)
                lineTo(480f, 480f)
                lineTo(360f, 880f)
                lineTo(310f, 729f)
                lineTo(139f, 900f)
                close()
            }
        }.build()
        return _RightClick!!
    }

@Suppress("ObjectPropertyName")
private var _RightClick: ImageVector? = null
