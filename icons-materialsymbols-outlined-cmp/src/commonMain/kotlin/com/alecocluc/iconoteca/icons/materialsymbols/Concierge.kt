package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Concierge: ImageVector
    get() {
        if (_Concierge != null) {
            return _Concierge!!
        }
        _Concierge = ImageVector.Builder(
            name = "Concierge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 880f)
                lineTo(400f, 820f)
                lineTo(920f, 820f)
                lineTo(920f, 880f)
                lineTo(400f, 880f)
                close()
                moveTo(440f, 760f)
                quadTo(440f, 679f, 491f, 618.5f)
                quadTo(542f, 558f, 620f, 544.25f)
                lineTo(620f, 519.7f)
                quadTo(620f, 503f, 631.5f, 491.5f)
                quadTo(643f, 480f, 660f, 480f)
                quadTo(677f, 480f, 688.5f, 491.5f)
                quadTo(700f, 503f, 700f, 520f)
                lineTo(700f, 544.36f)
                quadTo(777f, 558f, 828.5f, 618.5f)
                quadTo(880f, 679f, 880f, 760f)
                lineTo(440f, 760f)
                close()
                moveTo(511f, 700f)
                lineTo(808f, 700f)
                quadTo(790f, 656f, 750f, 628f)
                quadTo(710f, 600f, 660.21f, 600f)
                quadTo(609f, 600f, 569f, 628f)
                quadTo(529f, 656f, 511f, 700f)
                close()
                moveTo(660f, 700f)
                close()
                moveTo(40f, 518f)
                lineTo(40f, 124f)
                lineTo(255f, 124f)
                lineTo(255f, 181f)
                lineTo(566f, 92f)
                lineTo(880f, 188f)
                lineTo(880f, 235f)
                quadTo(880f, 272.5f, 850f, 298.75f)
                quadTo(820f, 325f, 782f, 325f)
                lineTo(668f, 325f)
                quadTo(668f, 344f, 644.5f, 379.5f)
                quadTo(621f, 415f, 604f, 422f)
                lineTo(349f, 518f)
                lineTo(40f, 518f)
                close()
                moveTo(100f, 458f)
                lineTo(194f, 458f)
                lineTo(194f, 184f)
                lineTo(100f, 184f)
                lineTo(100f, 458f)
                close()
                moveTo(255f, 458f)
                lineTo(339f, 458f)
                lineTo(584f, 365f)
                quadTo(593f, 362f, 598.5f, 348f)
                quadTo(604f, 334f, 604f, 325f)
                lineTo(527f, 325f)
                lineTo(412f, 363f)
                lineTo(390f, 305f)
                lineTo(519f, 265f)
                lineTo(782f, 265f)
                quadTo(796f, 265f, 807f, 255.25f)
                quadTo(818f, 245.5f, 818f, 232f)
                lineTo(562f, 154f)
                lineTo(255f, 244f)
                lineTo(255f, 458f)
                close()
            }
        }.build()
        return _Concierge!!
    }

@Suppress("ObjectPropertyName")
private var _Concierge: ImageVector? = null
