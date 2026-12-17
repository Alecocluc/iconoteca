package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PartyMode: ImageVector
    get() {
        if (_PartyMode != null) {
            return _PartyMode!!
        }
        _PartyMode = ImageVector.Builder(
            name = "PartyMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 694f)
                quadTo(552f, 694f, 601f, 643.5f)
                quadTo(650f, 593f, 650f, 520f)
                quadTo(650f, 515f, 649.5f, 512f)
                quadTo(649f, 509f, 647f, 504f)
                lineTo(587f, 504f)
                quadTo(586f, 509f, 588f, 512f)
                quadTo(590f, 515f, 590f, 520f)
                quadTo(590f, 565f, 557f, 599.5f)
                quadTo(524f, 634f, 480f, 634f)
                lineTo(351f, 634f)
                quadTo(369f, 661f, 404.5f, 677.5f)
                quadTo(440f, 694f, 480f, 694f)
                close()
                moveTo(310f, 544f)
                lineTo(365f, 544f)
                quadTo(366f, 539f, 368f, 532f)
                quadTo(370f, 525f, 370f, 520f)
                quadTo(370f, 476f, 402.5f, 445f)
                quadTo(435f, 414f, 480f, 414f)
                lineTo(611f, 414f)
                quadTo(588f, 387f, 553.5f, 370.5f)
                quadTo(519f, 354f, 480f, 354f)
                quadTo(407f, 354f, 358.5f, 401f)
                quadTo(310f, 448f, 310f, 520f)
                quadTo(310f, 525f, 310.5f, 532f)
                quadTo(311f, 539f, 310f, 544f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 244f, 98f, 225.5f)
                quadTo(116f, 207f, 140f, 207f)
                lineTo(287f, 207f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(673f, 207f)
                lineTo(820f, 207f)
                quadTo(843f, 207f, 861.5f, 225.5f)
                quadTo(880f, 244f, 880f, 267f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 861.5f, 822f)
                quadTo(843f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 267f)
                lineTo(645f, 267f)
                lineTo(572f, 180f)
                lineTo(388f, 180f)
                lineTo(315f, 267f)
                lineTo(140f, 267f)
                lineTo(140f, 780f)
                close()
                moveTo(480f, 523f)
                close()
            }
        }.build()
        return _PartyMode!!
    }

@Suppress("ObjectPropertyName")
private var _PartyMode: ImageVector? = null
