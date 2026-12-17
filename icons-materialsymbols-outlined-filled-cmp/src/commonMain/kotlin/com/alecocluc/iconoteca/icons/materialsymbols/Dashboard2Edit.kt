package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Dashboard2Edit: ImageVector
    get() {
        if (_Dashboard2Edit != null) {
            return _Dashboard2Edit!!
        }
        _Dashboard2Edit = ImageVector.Builder(
            name = "Dashboard2Edit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 450f)
                lineTo(450f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 450f)
                lineTo(450f, 450f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 510f)
                lineTo(470f, 510f)
                lineTo(470f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(80f, 450f)
                lineTo(80f, 160f)
                lineTo(390f, 160f)
                lineTo(390f, 450f)
                lineTo(80f, 450f)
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
                quadTo(911f, 651f, 902.09f, 660f)
                lineTo(683f, 880f)
                lineTo(560f, 880f)
                close()
                moveTo(823f, 656f)
                lineTo(860f, 617f)
                lineTo(823f, 580f)
                lineTo(785f, 618f)
                lineTo(823f, 656f)
                close()
            }
        }.build()
        return _Dashboard2Edit!!
    }

@Suppress("ObjectPropertyName")
private var _Dashboard2Edit: ImageVector? = null
