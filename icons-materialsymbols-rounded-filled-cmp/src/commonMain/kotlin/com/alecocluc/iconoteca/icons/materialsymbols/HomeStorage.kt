package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HomeStorage: ImageVector
    get() {
        if (_HomeStorage != null) {
            return _HomeStorage!!
        }
        _HomeStorage = ImageVector.Builder(
            name = "HomeStorage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251f, 840f)
                quadTo(229f, 840f, 212.5f, 826f)
                quadTo(196f, 812f, 192f, 790f)
                lineTo(126f, 395f)
                quadTo(124f, 381f, 132.5f, 370.5f)
                quadTo(141f, 360f, 155f, 360f)
                lineTo(805f, 360f)
                quadTo(819f, 360f, 827.5f, 370.5f)
                quadTo(836f, 381f, 834f, 395f)
                lineTo(768f, 790f)
                quadTo(764f, 812f, 747.5f, 826f)
                quadTo(731f, 840f, 709f, 840f)
                lineTo(251f, 840f)
                close()
                moveTo(400f, 580f)
                lineTo(560f, 580f)
                quadTo(573f, 580f, 581.5f, 571f)
                quadTo(590f, 562f, 590f, 550f)
                quadTo(590f, 537f, 581.5f, 528.5f)
                quadTo(573f, 520f, 560f, 520f)
                lineTo(400f, 520f)
                quadTo(388f, 520f, 379f, 528.5f)
                quadTo(370f, 537f, 370f, 550f)
                quadTo(370f, 562f, 379f, 571f)
                quadTo(388f, 580f, 400f, 580f)
                close()
                moveTo(240f, 300f)
                quadTo(228f, 300f, 219f, 291f)
                quadTo(210f, 282f, 210f, 270f)
                quadTo(210f, 257f, 219f, 248.5f)
                quadTo(228f, 240f, 240f, 240f)
                lineTo(720f, 240f)
                quadTo(733f, 240f, 741.5f, 248.5f)
                quadTo(750f, 257f, 750f, 270f)
                quadTo(750f, 282f, 741.5f, 291f)
                quadTo(733f, 300f, 720f, 300f)
                lineTo(240f, 300f)
                close()
                moveTo(320f, 180f)
                quadTo(308f, 180f, 299f, 171f)
                quadTo(290f, 162f, 290f, 150f)
                quadTo(290f, 137f, 299f, 128.5f)
                quadTo(308f, 120f, 320f, 120f)
                lineTo(640f, 120f)
                quadTo(653f, 120f, 661.5f, 128.5f)
                quadTo(670f, 137f, 670f, 150f)
                quadTo(670f, 162f, 661.5f, 171f)
                quadTo(653f, 180f, 640f, 180f)
                lineTo(320f, 180f)
                close()
            }
        }.build()
        return _HomeStorage!!
    }

@Suppress("ObjectPropertyName")
private var _HomeStorage: ImageVector? = null
