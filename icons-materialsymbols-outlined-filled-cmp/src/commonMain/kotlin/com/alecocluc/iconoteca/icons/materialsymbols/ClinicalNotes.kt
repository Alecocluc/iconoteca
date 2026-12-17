package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ClinicalNotes: ImageVector
    get() {
        if (_ClinicalNotes != null) {
            return _ClinicalNotes!!
        }
        _ClinicalNotes = ImageVector.Builder(
            name = "ClinicalNotes",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(595f, 595f)
                quadTo(560f, 560f, 560f, 510f)
                quadTo(560f, 460f, 595f, 425f)
                quadTo(630f, 390f, 680f, 390f)
                quadTo(730f, 390f, 765f, 425f)
                quadTo(800f, 460f, 800f, 510f)
                quadTo(800f, 560f, 765f, 595f)
                quadTo(730f, 630f, 680f, 630f)
                quadTo(630f, 630f, 595f, 595f)
                close()
                moveTo(440f, 910f)
                lineTo(440f, 794f)
                quadTo(440f, 773f, 450f, 754.5f)
                quadTo(460f, 736f, 478f, 725f)
                quadTo(506f, 708f, 536f, 695.5f)
                quadTo(566f, 683f, 598f, 675f)
                lineTo(680f, 781f)
                lineTo(762f, 675f)
                quadTo(794f, 683f, 823.5f, 695.5f)
                quadTo(853f, 708f, 881f, 725f)
                quadTo(899f, 736f, 909.5f, 754.5f)
                quadTo(920f, 773f, 920f, 794f)
                lineTo(920f, 910f)
                lineTo(440f, 910f)
                close()
                moveTo(380f, 794f)
                lineTo(380f, 840f)
                lineTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 427f)
                quadTo(817f, 382f, 774f, 356f)
                quadTo(731f, 330f, 680f, 330f)
                lineTo(680f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 340f)
                lineTo(621f, 340f)
                quadTo(583f, 354f, 553.5f, 383f)
                quadTo(524f, 412f, 510f, 450f)
                lineTo(280f, 450f)
                lineTo(280f, 510f)
                lineTo(500f, 510f)
                quadTo(500f, 541f, 510f, 569f)
                quadTo(520f, 597f, 538f, 620f)
                lineTo(280f, 620f)
                lineTo(280f, 680f)
                lineTo(437f, 680f)
                quadTo(410f, 700f, 395f, 730.5f)
                quadTo(380f, 761f, 380f, 794f)
                close()
            }
        }.build()
        return _ClinicalNotes!!
    }

@Suppress("ObjectPropertyName")
private var _ClinicalNotes: ImageVector? = null
