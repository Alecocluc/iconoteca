package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Cached: ImageVector
    get() {
        if (_Cached != null) {
            return _Cached!!
        }
        _Cached = ImageVector.Builder(
            name = "Cached",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(481f, 802f)
                quadTo(350f, 802f, 255.5f, 707.5f)
                quadTo(161f, 613f, 161f, 482f)
                lineTo(161f, 437f)
                lineTo(81f, 517f)
                lineTo(42f, 478f)
                lineTo(191f, 329f)
                lineTo(340f, 478f)
                lineTo(301f, 517f)
                lineTo(221f, 437f)
                lineTo(221f, 482f)
                quadTo(221f, 589f, 297.5f, 665.5f)
                quadTo(374f, 742f, 481f, 742f)
                quadTo(510f, 742f, 536f, 737f)
                quadTo(562f, 732f, 585f, 722f)
                lineTo(628f, 765f)
                quadTo(592f, 785f, 555.5f, 793.5f)
                quadTo(519f, 802f, 481f, 802f)
                close()
                moveTo(770f, 633f)
                lineTo(621f, 484f)
                lineTo(661f, 444f)
                lineTo(740f, 523f)
                lineTo(740f, 482f)
                quadTo(740f, 375f, 663.5f, 298.5f)
                quadTo(587f, 222f, 480f, 222f)
                quadTo(451f, 222f, 425f, 227.5f)
                quadTo(399f, 233f, 376f, 241f)
                lineTo(333f, 198f)
                quadTo(369f, 178f, 405.5f, 170f)
                quadTo(442f, 162f, 480f, 162f)
                quadTo(611f, 162f, 705.5f, 256.5f)
                quadTo(800f, 351f, 800f, 482f)
                lineTo(800f, 525f)
                lineTo(880f, 445f)
                lineTo(919f, 484f)
                lineTo(770f, 633f)
                close()
            }
        }.build()
        return _Cached!!
    }

@Suppress("ObjectPropertyName")
private var _Cached: ImageVector? = null
