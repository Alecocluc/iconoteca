package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Crown: ImageVector
    get() {
        if (_Crown != null) {
            return _Crown!!
        }
        _Crown = ImageVector.Builder(
            name = "Crown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(203f, 800f)
                lineTo(203f, 740f)
                lineTo(757f, 740f)
                lineTo(757f, 800f)
                lineTo(203f, 800f)
                close()
                moveTo(202f, 656f)
                lineTo(149f, 322f)
                quadTo(144f, 324f, 139.5f, 324.5f)
                quadTo(135f, 325f, 130f, 325f)
                quadTo(109f, 325f, 94.5f, 310.5f)
                quadTo(80f, 296f, 80f, 275f)
                quadTo(80f, 254f, 94.5f, 239f)
                quadTo(109f, 224f, 130f, 224f)
                quadTo(151f, 224f, 166f, 239f)
                quadTo(181f, 254f, 181f, 275f)
                quadTo(181f, 283f, 178.5f, 291f)
                quadTo(176f, 299f, 171f, 305f)
                lineTo(319f, 371f)
                lineTo(460f, 177f)
                quadTo(446f, 171f, 437.5f, 158.5f)
                quadTo(429f, 146f, 429f, 130f)
                quadTo(429f, 109f, 444f, 94.5f)
                quadTo(459f, 80f, 480f, 80f)
                quadTo(501f, 80f, 516f, 94.5f)
                quadTo(531f, 109f, 531f, 130f)
                quadTo(531f, 146f, 522.5f, 158.5f)
                quadTo(514f, 171f, 500f, 177f)
                lineTo(641f, 371f)
                lineTo(789f, 305f)
                quadTo(784f, 299f, 781.5f, 291f)
                quadTo(779f, 283f, 779f, 275f)
                quadTo(779f, 254f, 794f, 239f)
                quadTo(809f, 224f, 829f, 224f)
                quadTo(850f, 224f, 865f, 239f)
                quadTo(880f, 254f, 880f, 275f)
                quadTo(880f, 296f, 865f, 310.5f)
                quadTo(850f, 325f, 829f, 325f)
                quadTo(824f, 325f, 820f, 324f)
                quadTo(816f, 323f, 811f, 321f)
                lineTo(758f, 656f)
                lineTo(202f, 656f)
                close()
                moveTo(253f, 596f)
                lineTo(707f, 596f)
                lineTo(739f, 393f)
                lineTo(621f, 446f)
                lineTo(480f, 251f)
                lineTo(339f, 446f)
                lineTo(221f, 393f)
                lineTo(253f, 596f)
                close()
                moveTo(480f, 596f)
                close()
            }
        }.build()
        return _Crown!!
    }

@Suppress("ObjectPropertyName")
private var _Crown: ImageVector? = null
