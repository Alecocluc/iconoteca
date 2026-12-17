package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ConvertToText: ImageVector
    get() {
        if (_ConvertToText != null) {
            return _ConvertToText!!
        }
        _ConvertToText = ImageVector.Builder(
            name = "ConvertToText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 681f)
                lineTo(552f, 681f)
                lineTo(552f, 621f)
                lineTo(360f, 621f)
                lineTo(360f, 681f)
                close()
                moveTo(360f, 510f)
                lineTo(683f, 510f)
                lineTo(683f, 450f)
                lineTo(360f, 450f)
                lineTo(360f, 510f)
                close()
                moveTo(277f, 339f)
                lineTo(683f, 339f)
                lineTo(683f, 279f)
                lineTo(277f, 279f)
                lineTo(277f, 339f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(174f, 820f)
                quadTo(129f, 797f, 102f, 754.5f)
                quadTo(75f, 712f, 75f, 659f)
                quadTo(75f, 584f, 127.58f, 532f)
                quadTo(180.16f, 480f, 255f, 480f)
                lineTo(255f, 540f)
                quadTo(205f, 540f, 170f, 574.91f)
                quadTo(135f, 609.82f, 135f, 660f)
                quadTo(135f, 706f, 165f, 740f)
                quadTo(195f, 774f, 240f, 779f)
                lineTo(240f, 660f)
                lineTo(300f, 660f)
                lineTo(300f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(360f, 840f)
                lineTo(360f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 420f)
                lineTo(120f, 420f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(360f, 840f)
                close()
            }
        }.build()
        return _ConvertToText!!
    }

@Suppress("ObjectPropertyName")
private var _ConvertToText: ImageVector? = null
