package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EditDocument: ImageVector
    get() {
        if (_EditDocument != null) {
            return _EditDocument!!
        }
        _EditDocument = ImageVector.Builder(
            name = "EditDocument",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(560f, 80f)
                lineTo(800f, 320f)
                lineTo(800f, 462f)
                quadTo(783f, 465f, 767f, 473.5f)
                quadTo(751f, 482f, 738f, 495f)
                lineTo(500f, 732f)
                lineTo(500f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(560f, 880f)
                lineTo(560f, 757f)
                lineTo(781f, 537f)
                quadTo(790f, 528f, 801f, 524f)
                quadTo(812f, 520f, 823f, 520f)
                quadTo(835f, 520f, 846f, 524.5f)
                quadTo(857f, 529f, 866f, 538f)
                lineTo(903f, 575f)
                quadTo(912f, 584f, 916f, 595f)
                quadTo(920f, 606f, 920f, 617f)
                quadTo(920f, 628f, 915.5f, 639.5f)
                quadTo(911f, 651f, 902f, 660f)
                lineTo(683f, 880f)
                lineTo(560f, 880f)
                close()
                moveTo(823f, 656f)
                lineTo(860f, 617f)
                lineTo(823f, 580f)
                lineTo(785f, 618f)
                lineTo(823f, 656f)
                close()
                moveTo(520f, 360f)
                lineTo(740f, 360f)
                lineTo(520f, 140f)
                lineTo(740f, 360f)
                lineTo(520f, 140f)
                lineTo(520f, 360f)
                close()
            }
        }.build()
        return _EditDocument!!
    }

@Suppress("ObjectPropertyName")
private var _EditDocument: ImageVector? = null
