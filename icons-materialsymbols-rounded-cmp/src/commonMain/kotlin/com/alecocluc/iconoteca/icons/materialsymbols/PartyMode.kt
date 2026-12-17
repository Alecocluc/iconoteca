package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PartyMode: ImageVector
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
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 244f, 98f, 225.5f)
                quadTo(116f, 207f, 140f, 207f)
                lineTo(287f, 207f)
                lineTo(342f, 141f)
                quadTo(350f, 130f, 362f, 125f)
                quadTo(374f, 120f, 388f, 120f)
                lineTo(572f, 120f)
                quadTo(586f, 120f, 598f, 125f)
                quadTo(610f, 130f, 618f, 141f)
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
                moveTo(480f, 694f)
                quadTo(549f, 694f, 599.5f, 648f)
                quadTo(650f, 602f, 650f, 534f)
                quadTo(650f, 521.25f, 641.32f, 512.62f)
                quadTo(632.65f, 504f, 619.82f, 504f)
                quadTo(607f, 504f, 598.5f, 512.62f)
                quadTo(590f, 521.25f, 590f, 534f)
                quadTo(590f, 577f, 557.5f, 605.5f)
                quadTo(525f, 634f, 480f, 634f)
                lineTo(383f, 634f)
                quadTo(374.09f, 634f, 371.55f, 644f)
                quadTo(369f, 654f, 379f, 662f)
                quadTo(401f, 678f, 426.89f, 686f)
                quadTo(452.79f, 694f, 480f, 694f)
                close()
                moveTo(361.5f, 535.37f)
                quadTo(370f, 526.75f, 370f, 514f)
                quadTo(370f, 471f, 402.5f, 442.5f)
                quadTo(435f, 414f, 480f, 414f)
                lineTo(577f, 414f)
                quadTo(585.91f, 414f, 588.45f, 404f)
                quadTo(591f, 394f, 581f, 386f)
                quadTo(559f, 370f, 533.11f, 362f)
                quadTo(507.21f, 354f, 480f, 354f)
                quadTo(411f, 354f, 360.5f, 400f)
                quadTo(310f, 446f, 310f, 514f)
                quadTo(310f, 526.75f, 318.68f, 535.37f)
                quadTo(327.35f, 544f, 340.18f, 544f)
                quadTo(353f, 544f, 361.5f, 535.37f)
                close()
            }
        }.build()
        return _PartyMode!!
    }

@Suppress("ObjectPropertyName")
private var _PartyMode: ImageVector? = null
