package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NoteAlt: ImageVector
    get() {
        if (_NoteAlt != null) {
            return _NoteAlt!!
        }
        _NoteAlt = ImageVector.Builder(
            name = "NoteAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(385f, 120f)
                quadTo(390f, 85f, 417f, 62.5f)
                quadTo(444f, 40f, 480f, 40f)
                quadTo(516f, 40f, 543f, 62.5f)
                quadTo(570f, 85f, 575f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(504.5f, 152.5f)
                quadTo(515f, 142f, 515f, 128f)
                quadTo(515f, 114f, 504.5f, 103.5f)
                quadTo(494f, 93f, 480f, 93f)
                quadTo(466f, 93f, 455.5f, 103.5f)
                quadTo(445f, 114f, 445f, 128f)
                quadTo(445f, 142f, 455.5f, 152.5f)
                quadTo(466f, 163f, 480f, 163f)
                quadTo(494f, 163f, 504.5f, 152.5f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(301f, 671f)
                lineTo(334.13f, 671f)
                quadTo(339.65f, 671f, 344.82f, 669f)
                quadTo(350f, 667f, 355f, 662f)
                lineTo(601f, 416f)
                lineTo(542f, 355f)
                lineTo(295f, 602f)
                quadTo(290f, 607f, 288f, 612.16f)
                quadTo(286f, 617.31f, 286f, 622.81f)
                lineTo(286f, 656.5f)
                quadTo(286f, 662f, 290.5f, 666.5f)
                quadTo(295f, 671f, 301f, 671f)
                close()
                moveTo(619f, 398f)
                lineTo(658f, 359f)
                quadTo(665f, 352f, 665.5f, 343.5f)
                quadTo(666f, 335f, 658f, 327f)
                lineTo(629f, 299f)
                quadTo(621f, 291f, 613f, 291.5f)
                quadTo(605f, 292f, 598f, 299f)
                lineTo(560f, 337f)
                lineTo(619f, 398f)
                close()
            }
        }.build()
        return _NoteAlt!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAlt: ImageVector? = null
