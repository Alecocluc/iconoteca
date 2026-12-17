package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Emoticon: ImageVector
    get() {
        if (_Emoticon != null) {
            return _Emoticon!!
        }
        _Emoticon = ImageVector.Builder(
            name = "Emoticon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(249.9f, 680f)
                quadTo(229f, 680f, 214.5f, 665.5f)
                quadTo(200f, 651f, 200f, 630.1f)
                quadTo(200f, 610f, 214.5f, 595f)
                quadTo(229f, 580f, 249.9f, 580f)
                quadTo(270f, 580f, 285f, 595f)
                quadTo(300f, 610f, 300f, 630.1f)
                quadTo(300f, 651f, 285f, 665.5f)
                quadTo(270f, 680f, 249.9f, 680f)
                close()
                moveTo(249.9f, 380f)
                quadTo(229f, 380f, 214.5f, 365.5f)
                quadTo(200f, 351f, 200f, 330.1f)
                quadTo(200f, 310f, 214.5f, 295f)
                quadTo(229f, 280f, 249.9f, 280f)
                quadTo(270f, 280f, 285f, 295f)
                quadTo(300f, 310f, 300f, 330.1f)
                quadTo(300f, 351f, 285f, 365.5f)
                quadTo(270f, 380f, 249.9f, 380f)
                close()
                moveTo(430f, 510f)
                quadTo(417.25f, 510f, 408.63f, 501.32f)
                quadTo(400f, 492.65f, 400f, 479.82f)
                quadTo(400f, 467f, 408.63f, 458.5f)
                quadTo(417.25f, 450f, 430f, 450f)
                lineTo(530f, 450f)
                quadTo(542.75f, 450f, 551.38f, 458.68f)
                quadTo(560f, 467.35f, 560f, 480.18f)
                quadTo(560f, 493f, 551.38f, 501.5f)
                quadTo(542.75f, 510f, 530f, 510f)
                lineTo(430f, 510f)
                close()
                moveTo(700f, 480f)
                quadTo(700f, 422.42f, 683.46f, 369.1f)
                quadTo(666.93f, 315.79f, 635f, 271f)
                quadTo(627f, 260f, 627.5f, 247f)
                quadTo(628f, 234f, 638f, 226f)
                quadTo(648f, 218f, 660f, 219.5f)
                quadTo(672f, 221f, 680f, 232f)
                quadTo(717.89f, 285.21f, 738.95f, 347.97f)
                quadTo(760f, 410.72f, 760f, 480f)
                quadTo(760f, 537.42f, 745.5f, 589.71f)
                quadTo(731f, 642f, 705f, 688f)
                quadTo(699.2f, 699.09f, 687.6f, 702.04f)
                quadTo(676f, 705f, 665f, 698f)
                quadTo(654f, 691f, 652f, 678.5f)
                quadTo(650f, 666f, 656f, 655f)
                quadTo(676.84f, 614.78f, 688.42f, 571.3f)
                quadTo(700f, 527.83f, 700f, 480f)
                close()
            }
        }.build()
        return _Emoticon!!
    }

@Suppress("ObjectPropertyName")
private var _Emoticon: ImageVector? = null
