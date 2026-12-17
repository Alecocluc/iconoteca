package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HomeStorage: ImageVector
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
                quadTo(229.34f, 840f, 212.54f, 825.82f)
                quadTo(195.73f, 811.64f, 192f, 790f)
                lineTo(126f, 395f)
                quadTo(124f, 381f, 132.49f, 370.5f)
                quadTo(140.98f, 360f, 155f, 360f)
                lineTo(805f, 360f)
                quadTo(819.02f, 360f, 827.51f, 370.5f)
                quadTo(836f, 381f, 834f, 395f)
                lineTo(768f, 790f)
                quadTo(764.27f, 811.64f, 747.46f, 825.82f)
                quadTo(730.66f, 840f, 709f, 840f)
                lineTo(251f, 840f)
                close()
                moveTo(193f, 420f)
                lineTo(250f, 780f)
                lineTo(710f, 780f)
                lineTo(767f, 420f)
                lineTo(193f, 420f)
                close()
                moveTo(400f, 580f)
                lineTo(560f, 580f)
                quadTo(572.75f, 580f, 581.38f, 571f)
                quadTo(590f, 562f, 590f, 549.5f)
                quadTo(590f, 537f, 581.38f, 528.5f)
                quadTo(572.75f, 520f, 560f, 520f)
                lineTo(400f, 520f)
                quadTo(388f, 520f, 379f, 528.62f)
                quadTo(370f, 537.25f, 370f, 550f)
                quadTo(370f, 562f, 379f, 571f)
                quadTo(388f, 580f, 400f, 580f)
                close()
                moveTo(240f, 300f)
                quadTo(228f, 300f, 219f, 291f)
                quadTo(210f, 282f, 210f, 269.5f)
                quadTo(210f, 257f, 219f, 248.5f)
                quadTo(228f, 240f, 240f, 240f)
                lineTo(720f, 240f)
                quadTo(732.75f, 240f, 741.38f, 248.62f)
                quadTo(750f, 257.25f, 750f, 270f)
                quadTo(750f, 282f, 741.38f, 291f)
                quadTo(732.75f, 300f, 720f, 300f)
                lineTo(240f, 300f)
                close()
                moveTo(320f, 180f)
                quadTo(308f, 180f, 299f, 171f)
                quadTo(290f, 162f, 290f, 149.5f)
                quadTo(290f, 137f, 299f, 128.5f)
                quadTo(308f, 120f, 320f, 120f)
                lineTo(640f, 120f)
                quadTo(652.75f, 120f, 661.38f, 128.62f)
                quadTo(670f, 137.25f, 670f, 150f)
                quadTo(670f, 162f, 661.38f, 171f)
                quadTo(652.75f, 180f, 640f, 180f)
                lineTo(320f, 180f)
                close()
                moveTo(250f, 780f)
                lineTo(710f, 780f)
                lineTo(250f, 780f)
                close()
            }
        }.build()
        return _HomeStorage!!
    }

@Suppress("ObjectPropertyName")
private var _HomeStorage: ImageVector? = null
