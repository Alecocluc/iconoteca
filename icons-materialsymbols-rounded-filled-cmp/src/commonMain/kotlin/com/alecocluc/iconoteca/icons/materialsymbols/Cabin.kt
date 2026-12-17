package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Cabin: ImageVector
    get() {
        if (_Cabin != null) {
            return _Cabin!!
        }
        _Cabin = ImageVector.Builder(
            name = "Cabin",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 680f)
                lineTo(220f, 680f)
                lineTo(220f, 780f)
                close()
                moveTo(220f, 620f)
                lineTo(740f, 620f)
                lineTo(740f, 520f)
                lineTo(220f, 520f)
                lineTo(220f, 620f)
                close()
                moveTo(220f, 460f)
                lineTo(740f, 460f)
                lineTo(740f, 393f)
                lineTo(697f, 360f)
                lineTo(264f, 360f)
                lineTo(220f, 393f)
                lineTo(220f, 460f)
                close()
                moveTo(343f, 300f)
                lineTo(618f, 300f)
                lineTo(480f, 195f)
                lineTo(343f, 300f)
                close()
                moveTo(160f, 780f)
                lineTo(160f, 439f)
                lineTo(100f, 485f)
                quadTo(90f, 493f, 78f, 491f)
                quadTo(66f, 489f, 58f, 479f)
                quadTo(50f, 469f, 52f, 457f)
                quadTo(54f, 445f, 64f, 437f)
                lineTo(160f, 364f)
                lineTo(160f, 270f)
                quadTo(160f, 257f, 168.5f, 248.5f)
                quadTo(177f, 240f, 190f, 240f)
                quadTo(203f, 240f, 211.5f, 248.5f)
                quadTo(220f, 257f, 220f, 270f)
                lineTo(220f, 318f)
                lineTo(444f, 148f)
                quadTo(460f, 136f, 480f, 136f)
                quadTo(500f, 136f, 516f, 148f)
                lineTo(897f, 438f)
                quadTo(907f, 446f, 908.5f, 458f)
                quadTo(910f, 470f, 902f, 480f)
                quadTo(894f, 490f, 882.5f, 491.5f)
                quadTo(871f, 493f, 861f, 485f)
                lineTo(800f, 439f)
                lineTo(800f, 780f)
                quadTo(800f, 805f, 782.5f, 822.5f)
                quadTo(765f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                quadTo(195f, 840f, 177.5f, 822.5f)
                quadTo(160f, 805f, 160f, 780f)
                close()
                moveTo(195f, 200f)
                quadTo(180f, 200f, 170.5f, 189f)
                quadTo(161f, 178f, 166f, 165f)
                quadTo(177f, 131f, 206f, 110.5f)
                quadTo(235f, 90f, 270f, 90f)
                quadTo(284f, 90f, 296f, 83f)
                quadTo(308f, 76f, 314f, 63f)
                quadTo(319f, 54f, 326.5f, 47f)
                quadTo(334f, 40f, 345f, 40f)
                quadTo(360f, 40f, 369.5f, 51f)
                quadTo(379f, 62f, 374f, 75f)
                quadTo(362f, 109f, 333.5f, 129.5f)
                quadTo(305f, 150f, 270f, 150f)
                quadTo(256f, 150f, 244.5f, 157.5f)
                quadTo(233f, 165f, 226f, 177f)
                quadTo(221f, 186f, 213.5f, 193f)
                quadTo(206f, 200f, 195f, 200f)
                close()
            }
        }.build()
        return _Cabin!!
    }

@Suppress("ObjectPropertyName")
private var _Cabin: ImageVector? = null
