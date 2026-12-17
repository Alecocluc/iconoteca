package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StrikethroughS: ImageVector
    get() {
        if (_StrikethroughS != null) {
            return _StrikethroughS!!
        }
        _StrikethroughS = ImageVector.Builder(
            name = "StrikethroughS",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(504f, 800f)
                quadTo(426f, 800f, 362f, 758.5f)
                quadTo(298f, 717f, 269f, 647f)
                lineTo(338f, 618f)
                quadTo(358f, 666f, 403f, 695f)
                quadTo(448f, 724f, 504f, 724f)
                quadTo(556f, 724f, 587f, 697f)
                quadTo(618f, 670f, 618f, 624f)
                quadTo(618f, 601f, 608.5f, 575.5f)
                quadTo(599f, 550f, 582f, 530f)
                lineTo(666f, 530f)
                quadTo(680f, 553f, 687f, 576f)
                quadTo(694f, 599f, 694f, 624f)
                quadTo(694f, 702f, 641f, 751f)
                quadTo(588f, 800f, 504f, 800f)
                close()
                moveTo(80f, 470f)
                lineTo(80f, 410f)
                lineTo(880f, 410f)
                lineTo(880f, 470f)
                lineTo(80f, 470f)
                close()
                moveTo(474f, 154f)
                quadTo(540f, 154f, 591f, 185f)
                quadTo(642f, 216f, 666f, 271f)
                lineTo(597f, 302f)
                quadTo(583f, 268f, 550.5f, 249f)
                quadTo(518f, 230f, 474f, 230f)
                quadTo(425f, 230f, 395f, 254f)
                quadTo(365f, 278f, 365f, 320f)
                quadTo(365f, 328f, 366f, 335f)
                quadTo(367f, 342f, 369f, 350f)
                lineTo(295f, 350f)
                quadTo(293f, 342f, 292f, 334f)
                quadTo(291f, 326f, 291f, 318f)
                quadTo(291f, 245f, 342f, 199.5f)
                quadTo(393f, 154f, 474f, 154f)
                close()
            }
        }.build()
        return _StrikethroughS!!
    }

@Suppress("ObjectPropertyName")
private var _StrikethroughS: ImageVector? = null
