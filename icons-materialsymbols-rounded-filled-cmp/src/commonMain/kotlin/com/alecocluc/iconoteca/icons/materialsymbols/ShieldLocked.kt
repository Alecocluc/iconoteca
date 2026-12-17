package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShieldLocked: ImageVector
    get() {
        if (_ShieldLocked != null) {
            return _ShieldLocked!!
        }
        _ShieldLocked = ImageVector.Builder(
            name = "ShieldLocked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(470.12f, 875f)
                quadTo(465.56f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 704.45f)
                quadTo(160f, 583.89f, 160f, 437f)
                lineTo(160f, 241f)
                quadTo(160f, 221.74f, 170.88f, 206.34f)
                quadTo(181.75f, 190.93f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778.25f, 190.93f, 789.13f, 206.34f)
                quadTo(800f, 221.74f, 800f, 241f)
                lineTo(800f, 456f)
                quadTo(800f, 469.81f, 790.5f, 479.41f)
                quadTo(781f, 489f, 767f, 490f)
                quadTo(730f, 492f, 699.5f, 503.5f)
                quadTo(669f, 515f, 640f, 541.96f)
                quadTo(613f, 567.06f, 597f, 600.53f)
                quadTo(581f, 634f, 581f, 674f)
                lineTo(581f, 816f)
                quadTo(581f, 844f, 553.5f, 853f)
                quadTo(526f, 862f, 499f, 872f)
                quadTo(494.44f, 874f, 489.88f, 875f)
                quadTo(485.32f, 876f, 480f, 876f)
                quadTo(474.68f, 876f, 470.12f, 875f)
                close()
                moveTo(675f, 880f)
                quadTo(657.71f, 880f, 645.35f, 867.65f)
                quadTo(633f, 855.29f, 633f, 838f)
                lineTo(633f, 716f)
                quadTo(633f, 698.71f, 645.35f, 686.35f)
                quadTo(657.71f, 674f, 675f, 674f)
                lineTo(675f, 634f)
                quadTo(675f, 598.52f, 698.5f, 573.26f)
                quadTo(722f, 548f, 757f, 548f)
                quadTo(792f, 548f, 815f, 573.26f)
                quadTo(838f, 598.52f, 838f, 634f)
                lineTo(838f, 674f)
                lineTo(839f, 674f)
                quadTo(855.88f, 674f, 867.94f, 686.35f)
                quadTo(880f, 698.71f, 880f, 716f)
                lineTo(880f, 838f)
                quadTo(880f, 855.29f, 867.94f, 867.65f)
                quadTo(855.88f, 880f, 839f, 880f)
                lineTo(675f, 880f)
                close()
                moveTo(715f, 674f)
                lineTo(799f, 674f)
                lineTo(799f, 634f)
                quadTo(799f, 615f, 786.89f, 601.5f)
                quadTo(774.79f, 588f, 756.89f, 588f)
                quadTo(739f, 588f, 727f, 601.5f)
                quadTo(715f, 615f, 715f, 634f)
                lineTo(715f, 674f)
                close()
            }
        }.build()
        return _ShieldLocked!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldLocked: ImageVector? = null
