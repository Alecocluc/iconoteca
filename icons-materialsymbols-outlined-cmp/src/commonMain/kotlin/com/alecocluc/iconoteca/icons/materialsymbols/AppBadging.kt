package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AppBadging: ImageVector
    get() {
        if (_AppBadging != null) {
            return _AppBadging!!
        }
        _AppBadging = ImageVector.Builder(
            name = "AppBadging",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(80f, 480f)
                quadTo(80f, 385f, 120.5f, 305f)
                quadTo(161f, 225f, 228f, 170f)
                quadTo(295f, 115f, 381.5f, 91.5f)
                quadTo(468f, 68f, 562f, 88f)
                quadTo(574f, 90f, 580.5f, 101f)
                quadTo(587f, 112f, 583f, 124f)
                quadTo(579f, 136f, 568f, 142f)
                quadTo(557f, 148f, 544f, 146f)
                quadTo(466f, 131f, 394f, 150.5f)
                quadTo(322f, 170f, 265f, 217f)
                quadTo(208f, 264f, 174f, 331.5f)
                quadTo(140f, 399f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                quadTo(560f, 820f, 627.5f, 786.5f)
                quadTo(695f, 753f, 742f, 696f)
                quadTo(791f, 637f, 810f, 564f)
                quadTo(829f, 491f, 814f, 416f)
                quadTo(812f, 403f, 818f, 392f)
                quadTo(824f, 381f, 836f, 377f)
                quadTo(848f, 373f, 859f, 379.5f)
                quadTo(870f, 386f, 872f, 398f)
                quadTo(891f, 490f, 868f, 576.5f)
                quadTo(845f, 663f, 791f, 731f)
                quadTo(734f, 803f, 653f, 841.5f)
                quadTo(572f, 880f, 480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                close()
                moveTo(720f, 350f)
                quadTo(675f, 350f, 642.5f, 317.5f)
                quadTo(610f, 285f, 610f, 240f)
                quadTo(610f, 194f, 642.5f, 162f)
                quadTo(675f, 130f, 720f, 130f)
                quadTo(766f, 130f, 798f, 162f)
                quadTo(830f, 194f, 830f, 240f)
                quadTo(830f, 285f, 798f, 317.5f)
                quadTo(766f, 350f, 720f, 350f)
                close()
            }
        }.build()
        return _AppBadging!!
    }

@Suppress("ObjectPropertyName")
private var _AppBadging: ImageVector? = null
