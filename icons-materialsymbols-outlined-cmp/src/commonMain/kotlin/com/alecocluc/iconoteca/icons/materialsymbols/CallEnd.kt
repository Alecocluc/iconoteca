package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CallEnd: ImageVector
    get() {
        if (_CallEnd != null) {
            return _CallEnd!!
        }
        _CallEnd = ImageVector.Builder(
            name = "CallEnd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 654f)
                lineTo(42f, 560f)
                quadTo(33f, 551f, 33.5f, 539f)
                quadTo(34f, 527f, 42f, 517f)
                quadTo(124f, 421f, 239f, 370.5f)
                quadTo(354f, 320f, 480f, 320f)
                quadTo(606f, 320f, 721f, 370.5f)
                quadTo(836f, 421f, 918f, 517f)
                quadTo(926f, 527f, 926.5f, 539f)
                quadTo(927f, 551f, 918f, 560f)
                lineTo(824f, 654f)
                quadTo(816f, 662f, 801f, 663f)
                quadTo(786f, 664f, 777f, 657f)
                lineTo(663f, 572f)
                quadTo(657f, 567.5f, 654f, 561.5f)
                quadTo(651f, 555.5f, 651f, 548f)
                lineTo(651f, 409f)
                quadTo(609f, 393f, 565.5f, 386.5f)
                quadTo(522f, 380f, 480f, 380f)
                quadTo(438f, 380f, 394.5f, 386.5f)
                quadTo(351f, 393f, 309f, 409f)
                lineTo(309f, 548f)
                quadTo(309f, 555.5f, 306f, 561.5f)
                quadTo(303f, 567.5f, 297f, 572f)
                lineTo(182.81f, 657.28f)
                quadTo(171f, 666f, 158.31f, 665.08f)
                quadTo(145.63f, 664.15f, 136f, 654f)
                close()
                moveTo(244f, 434f)
                quadTo(206f, 453f, 171f, 479.5f)
                quadTo(136f, 506f, 104f, 536f)
                lineTo(161f, 595f)
                lineTo(244f, 534f)
                lineTo(244f, 434f)
                close()
                moveTo(711f, 430f)
                lineTo(711f, 528f)
                lineTo(798f, 594f)
                lineTo(856f, 536f)
                quadTo(824f, 503f, 787.5f, 477.5f)
                quadTo(751f, 452f, 711f, 430f)
                close()
                moveTo(244f, 434f)
                close()
                moveTo(711f, 430f)
                close()
            }
        }.build()
        return _CallEnd!!
    }

@Suppress("ObjectPropertyName")
private var _CallEnd: ImageVector? = null
