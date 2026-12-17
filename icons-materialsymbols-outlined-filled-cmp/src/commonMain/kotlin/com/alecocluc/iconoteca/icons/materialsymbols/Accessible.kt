package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Accessible: ImageVector
    get() {
        if (_Accessible != null) {
            return _Accessible!!
        }
        _Accessible = ImageVector.Builder(
            name = "Accessible",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430.5f, 204.5f)
                quadTo(409f, 183f, 409f, 153f)
                quadTo(409f, 123f, 430.5f, 101.5f)
                quadTo(452f, 80f, 482f, 80f)
                quadTo(512f, 80f, 533.5f, 101.5f)
                quadTo(555f, 123f, 555f, 153f)
                quadTo(555f, 183f, 533.5f, 204.5f)
                quadTo(512f, 226f, 482f, 226f)
                quadTo(452f, 226f, 430.5f, 204.5f)
                close()
                moveTo(696f, 880f)
                lineTo(696f, 671f)
                lineTo(482f, 671f)
                quadTo(452f, 671f, 431f, 650f)
                quadTo(410f, 629f, 410f, 599f)
                lineTo(410f, 352f)
                quadTo(410f, 322f, 431f, 301f)
                quadTo(452f, 280f, 482f, 280f)
                quadTo(505f, 280f, 521f, 289f)
                quadTo(537f, 298f, 559f, 324f)
                quadTo(601f, 373f, 651f, 406f)
                quadTo(701f, 439f, 760f, 441f)
                lineTo(760f, 501f)
                quadTo(709f, 501f, 655f, 476f)
                quadTo(601f, 451f, 551f, 409f)
                lineTo(551f, 592f)
                lineTo(684f, 592f)
                quadTo(714f, 592f, 735f, 613f)
                quadTo(756f, 634f, 756f, 664f)
                lineTo(756f, 880f)
                lineTo(696f, 880f)
                close()
                moveTo(396f, 880f)
                quadTo(313f, 880f, 256.5f, 823.5f)
                quadTo(200f, 767f, 200f, 684f)
                quadTo(200f, 616f, 249.5f, 558.5f)
                quadTo(299f, 501f, 380f, 492f)
                lineTo(380f, 553f)
                quadTo(326f, 558f, 293.5f, 597.5f)
                quadTo(261f, 637f, 261f, 684f)
                quadTo(261f, 742f, 299.5f, 781f)
                quadTo(338f, 820f, 396f, 820f)
                quadTo(443f, 820f, 483f, 787.5f)
                quadTo(523f, 755f, 527f, 701f)
                lineTo(588f, 701f)
                quadTo(580f, 781f, 522f, 830.5f)
                quadTo(464f, 880f, 396f, 880f)
                close()
            }
        }.build()
        return _Accessible!!
    }

@Suppress("ObjectPropertyName")
private var _Accessible: ImageVector? = null
