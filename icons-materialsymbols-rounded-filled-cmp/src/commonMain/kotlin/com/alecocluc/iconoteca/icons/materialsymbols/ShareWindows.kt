package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShareWindows: ImageVector
    get() {
        if (_ShareWindows != null) {
            return _ShareWindows!!
        }
        _ShareWindows = ImageVector.Builder(
            name = "ShareWindows",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(308.5f, 581.37f)
                quadTo(300f, 572.75f, 300f, 560f)
                lineTo(300f, 350f)
                quadTo(300f, 325.25f, 317.63f, 307.62f)
                quadTo(335.25f, 290f, 360f, 290f)
                lineTo(710f, 290f)
                lineTo(618f, 198f)
                quadTo(609f, 189f, 609.5f, 177f)
                quadTo(610f, 165f, 618.84f, 156f)
                quadTo(627.68f, 147f, 639.84f, 147f)
                quadTo(652f, 147f, 661f, 156f)
                lineTo(804f, 299f)
                quadTo(813f, 308f, 813f, 320f)
                quadTo(813f, 332f, 804f, 341f)
                lineTo(661f, 485f)
                quadTo(652f, 494f, 640f, 494f)
                quadTo(628f, 494f, 618.88f, 484.95f)
                quadTo(609.76f, 475.89f, 609.38f, 463.45f)
                quadTo(609f, 451f, 618f, 442f)
                lineTo(710f, 350f)
                lineTo(360f, 350f)
                lineTo(360f, 560f)
                quadTo(360f, 572.75f, 351.32f, 581.37f)
                quadTo(342.65f, 590f, 329.82f, 590f)
                quadTo(317f, 590f, 308.5f, 581.37f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 170f)
                quadTo(120f, 157.25f, 128.68f, 148.62f)
                quadTo(137.35f, 140f, 150.18f, 140f)
                quadTo(163f, 140f, 171.5f, 148.62f)
                quadTo(180f, 157.25f, 180f, 170f)
                lineTo(180f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 620f)
                quadTo(700f, 607.25f, 708.68f, 598.62f)
                quadTo(717.35f, 590f, 730.18f, 590f)
                quadTo(743f, 590f, 751.5f, 598.62f)
                quadTo(760f, 607.25f, 760f, 620f)
                lineTo(760f, 780f)
                quadTo(760f, 804.75f, 742.38f, 822.37f)
                quadTo(724.75f, 840f, 700f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _ShareWindows!!
    }

@Suppress("ObjectPropertyName")
private var _ShareWindows: ImageVector? = null
