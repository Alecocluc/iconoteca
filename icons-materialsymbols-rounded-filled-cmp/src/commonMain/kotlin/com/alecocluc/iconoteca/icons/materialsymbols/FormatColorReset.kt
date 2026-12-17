package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatColorReset: ImageVector
    get() {
        if (_FormatColorReset != null) {
            return _FormatColorReset!!
        }
        _FormatColorReset = ImageVector.Builder(
            name = "FormatColorReset",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(705f, 302f)
                quadTo(749f, 346f, 774.5f, 403f)
                quadTo(800f, 460f, 800f, 526f)
                quadTo(800f, 556f, 793f, 588f)
                quadTo(786f, 620f, 774f, 649f)
                quadTo(769f, 663f, 755f, 665.5f)
                quadTo(741f, 668f, 730f, 657f)
                lineTo(337f, 264f)
                quadTo(328f, 255f, 328f, 243f)
                quadTo(328f, 231f, 337f, 222f)
                lineTo(448f, 111f)
                quadTo(455f, 104f, 463.5f, 101f)
                quadTo(472f, 98f, 480f, 98f)
                quadTo(488f, 98f, 496.5f, 101f)
                quadTo(505f, 104f, 512f, 111f)
                lineTo(705f, 302f)
                close()
                moveTo(480f, 840f)
                quadTo(348f, 840f, 254f, 748.5f)
                quadTo(160f, 657f, 160f, 525f)
                quadTo(160f, 468f, 177f, 419f)
                quadTo(194f, 370f, 230f, 328f)
                lineTo(78f, 176f)
                quadTo(69f, 167f, 69f, 154.5f)
                quadTo(69f, 142f, 78f, 133f)
                quadTo(87f, 124f, 99.5f, 124f)
                quadTo(112f, 124f, 121f, 133f)
                lineTo(828f, 840f)
                quadTo(837f, 849f, 837f, 861f)
                quadTo(837f, 873f, 828f, 882f)
                quadTo(819f, 891f, 806.5f, 891f)
                quadTo(794f, 891f, 785f, 882f)
                lineTo(676f, 774f)
                quadTo(638f, 805f, 586f, 822.5f)
                quadTo(534f, 840f, 480f, 840f)
                close()
            }
        }.build()
        return _FormatColorReset!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorReset: ImageVector? = null
