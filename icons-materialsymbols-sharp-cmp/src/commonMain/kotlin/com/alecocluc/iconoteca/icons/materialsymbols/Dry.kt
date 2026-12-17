package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Dry: ImageVector
    get() {
        if (_Dry != null) {
            return _Dry!!
        }
        _Dry = ImageVector.Builder(
            name = "Dry",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(619f, 310f)
                quadTo(625f, 271f, 616f, 242f)
                quadTo(607f, 213f, 578f, 175f)
                quadTo(553f, 143f, 545f, 110f)
                quadTo(537f, 77f, 544f, 30f)
                lineTo(600f, 30f)
                quadTo(592f, 70f, 600.5f, 96.5f)
                quadTo(609f, 123f, 643f, 169f)
                quadTo(667f, 201f, 675f, 233.5f)
                quadTo(683f, 266f, 676f, 310f)
                lineTo(619f, 310f)
                close()
                moveTo(779f, 310f)
                quadTo(785f, 271f, 776f, 242f)
                quadTo(767f, 213f, 738f, 175f)
                quadTo(713f, 143f, 705f, 110f)
                quadTo(697f, 77f, 704f, 30f)
                lineTo(760f, 30f)
                quadTo(752f, 70f, 760.5f, 96.5f)
                quadTo(769f, 123f, 803f, 169f)
                quadTo(827f, 201f, 835f, 233.5f)
                quadTo(843f, 266f, 836f, 310f)
                lineTo(779f, 310f)
                close()
                moveTo(760f, 880f)
                lineTo(80f, 880f)
                lineTo(80f, 453f)
                lineTo(454f, 212f)
                lineTo(508f, 266f)
                lineTo(424f, 400f)
                lineTo(800f, 400f)
                lineTo(800f, 460f)
                lineTo(316f, 460f)
                lineTo(407f, 313f)
                lineTo(140f, 487f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                close()
                moveTo(480f, 600f)
                lineTo(480f, 540f)
                lineTo(880f, 540f)
                lineTo(880f, 600f)
                lineTo(480f, 600f)
                close()
                moveTo(480f, 740f)
                lineTo(480f, 680f)
                lineTo(840f, 680f)
                lineTo(840f, 740f)
                lineTo(480f, 740f)
                close()
                moveTo(310f, 627f)
                close()
            }
        }.build()
        return _Dry!!
    }

@Suppress("ObjectPropertyName")
private var _Dry: ImageVector? = null
