package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.History: ImageVector
    get() {
        if (_History != null) {
            return _History!!
        }
        _History = ImageVector.Builder(
            name = "History",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(477f, 840f)
                quadTo(328f, 840f, 224f, 734.5f)
                quadTo(120f, 629f, 120f, 479f)
                lineTo(180f, 479f)
                quadTo(180f, 604f, 266f, 692f)
                quadTo(352f, 780f, 477f, 780f)
                quadTo(604f, 780f, 692f, 691f)
                quadTo(780f, 602f, 780f, 475f)
                quadTo(780f, 351f, 691f, 265.5f)
                quadTo(602f, 180f, 477f, 180f)
                quadTo(409f, 180f, 349.5f, 211f)
                quadTo(290f, 242f, 246f, 293f)
                lineTo(351f, 293f)
                lineTo(351f, 353f)
                lineTo(142f, 353f)
                lineTo(142f, 145f)
                lineTo(202f, 145f)
                lineTo(202f, 251f)
                quadTo(254f, 190f, 325.5f, 155f)
                quadTo(397f, 120f, 477f, 120f)
                quadTo(552f, 120f, 618f, 148f)
                quadTo(684f, 176f, 733.5f, 224.5f)
                quadTo(783f, 273f, 811.5f, 338f)
                quadTo(840f, 403f, 840f, 478f)
                quadTo(840f, 553f, 811.5f, 619f)
                quadTo(783f, 685f, 733.5f, 734f)
                quadTo(684f, 783f, 618f, 811.5f)
                quadTo(552f, 840f, 477f, 840f)
                close()
                moveTo(605f, 643f)
                lineTo(451f, 491f)
                lineTo(451f, 277f)
                lineTo(511f, 277f)
                lineTo(511f, 466f)
                lineTo(648f, 600f)
                lineTo(605f, 643f)
                close()
            }
        }.build()
        return _History!!
    }

@Suppress("ObjectPropertyName")
private var _History: ImageVector? = null
