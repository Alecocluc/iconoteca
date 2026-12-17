package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SpatialAudio: ImageVector
    get() {
        if (_SpatialAudio != null) {
            return _SpatialAudio!!
        }
        _SpatialAudio = ImageVector.Builder(
            name = "SpatialAudio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(920f, 401f)
                quadTo(848f, 401f, 781.5f, 374f)
                quadTo(715f, 347f, 664f, 296f)
                quadTo(613f, 245f, 585.5f, 178.5f)
                quadTo(558f, 112f, 558f, 40f)
                lineTo(619f, 40f)
                quadTo(619f, 100f, 642f, 155.5f)
                quadTo(665f, 211f, 707f, 253f)
                quadTo(749f, 295f, 804.5f, 318f)
                quadTo(860f, 341f, 920f, 341f)
                lineTo(920f, 401f)
                close()
                moveTo(921f, 222f)
                quadTo(885f, 222f, 851.5f, 208.5f)
                quadTo(818f, 195f, 792f, 169f)
                quadTo(766f, 143f, 752.5f, 109.5f)
                quadTo(739f, 76f, 739f, 40f)
                lineTo(799f, 40f)
                quadTo(799f, 64f, 808f, 86.5f)
                quadTo(817f, 109f, 834f, 126f)
                quadTo(851f, 143f, 874f, 152.5f)
                quadTo(897f, 162f, 921f, 162f)
                lineTo(921f, 222f)
                close()
                moveTo(400f, 519f)
                quadTo(334f, 519f, 292f, 477f)
                quadTo(250f, 435f, 250f, 369f)
                quadTo(250f, 303f, 292f, 261f)
                quadTo(334f, 219f, 400f, 219f)
                quadTo(466f, 219f, 508f, 261f)
                quadTo(550f, 303f, 550f, 369f)
                quadTo(550f, 435f, 508f, 477f)
                quadTo(466f, 519f, 400f, 519f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 746f)
                quadTo(80f, 708f, 99f, 681.5f)
                quadTo(118f, 655f, 148f, 640f)
                quadTo(199f, 614f, 268.5f, 597f)
                quadTo(338f, 580f, 400f, 580f)
                quadTo(462f, 580f, 531f, 597f)
                quadTo(600f, 614f, 651f, 640f)
                quadTo(681f, 655f, 700.5f, 681.5f)
                quadTo(720f, 708f, 720f, 746f)
                lineTo(720f, 840f)
                lineTo(80f, 840f)
                close()
            }
        }.build()
        return _SpatialAudio!!
    }

@Suppress("ObjectPropertyName")
private var _SpatialAudio: ImageVector? = null
