package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Recycling: ImageVector
    get() {
        if (_Recycling != null) {
            return _Recycling!!
        }
        _Recycling = ImageVector.Builder(
            name = "Recycling",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(368f, 368f)
                lineTo(457f, 221f)
                lineTo(398f, 123f)
                quadTo(386f, 103f, 363.5f, 103f)
                quadTo(341f, 103f, 329f, 123f)
                lineTo(231f, 286f)
                lineTo(368f, 368f)
                close()
                moveTo(755f, 640f)
                lineTo(666f, 492f)
                lineTo(805f, 412f)
                lineTo(869f, 519f)
                quadTo(880f, 536f, 881f, 557f)
                quadTo(882f, 578f, 872f, 596f)
                quadTo(862f, 616f, 842.5f, 628f)
                quadTo(823f, 640f, 800f, 640f)
                lineTo(755f, 640f)
                close()
                moveTo(640f, 920f)
                lineTo(480f, 760f)
                lineTo(640f, 600f)
                lineTo(640f, 680f)
                lineTo(830f, 680f)
                lineTo(772f, 796f)
                quadTo(761f, 816f, 742f, 828f)
                quadTo(723f, 840f, 700f, 840f)
                lineTo(640f, 840f)
                lineTo(640f, 920f)
                close()
                moveTo(253f, 840f)
                quadTo(233f, 840f, 216.5f, 829.5f)
                quadTo(200f, 819f, 192f, 802f)
                quadTo(184f, 786f, 184.5f, 768.5f)
                quadTo(185f, 751f, 194f, 736f)
                lineTo(228f, 680f)
                lineTo(400f, 680f)
                lineTo(400f, 840f)
                lineTo(253f, 840f)
                close()
                moveTo(154f, 726f)
                lineTo(89f, 596f)
                quadTo(80f, 578f, 80.5f, 557.5f)
                quadTo(81f, 537f, 92f, 519f)
                lineTo(108f, 492f)
                lineTo(40f, 451f)
                lineTo(259f, 396f)
                lineTo(314f, 616f)
                lineTo(245f, 574f)
                lineTo(154f, 726f)
                close()
                moveTo(694f, 384f)
                lineTo(475f, 329f)
                lineTo(544f, 288f)
                lineTo(419f, 80f)
                lineTo(560f, 80f)
                quadTo(581f, 80f, 599.5f, 90.5f)
                quadTo(618f, 101f, 629f, 119f)
                lineTo(681f, 206f)
                lineTo(749f, 164f)
                lineTo(694f, 384f)
                close()
            }
        }.build()
        return _Recycling!!
    }

@Suppress("ObjectPropertyName")
private var _Recycling: ImageVector? = null
