package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ClinicalNotes: ImageVector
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
                lineTo(440f, 741f)
                quadTo(477f, 718f, 516.5f, 702f)
                quadTo(556f, 686f, 598f, 675f)
                lineTo(680f, 781f)
                lineTo(762f, 675f)
                quadTo(804f, 683f, 843f, 701f)
                quadTo(882f, 719f, 920f, 741f)
                lineTo(920f, 910f)
                lineTo(440f, 910f)
                close()
                moveTo(380f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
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
                lineTo(380f, 680f)
                lineTo(380f, 840f)
                close()
            }
        }.build()
        return _ClinicalNotes!!
    }

@Suppress("ObjectPropertyName")
private var _ClinicalNotes: ImageVector? = null
