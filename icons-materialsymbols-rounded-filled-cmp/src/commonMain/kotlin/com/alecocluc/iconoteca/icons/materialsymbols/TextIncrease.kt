package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextIncrease: ImageVector
    get() {
        if (_TextIncrease != null) {
            return _TextIncrease!!
        }
        _TextIncrease = ImageVector.Builder(
            name = "TextIncrease",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 610f)
                lineTo(123f, 738f)
                quadTo(119f, 748f, 110.44f, 754f)
                quadTo(101.89f, 760f, 91f, 760f)
                quadTo(72f, 760f, 62f, 744.5f)
                quadTo(52f, 729f, 59f, 712f)
                lineTo(251f, 224f)
                quadTo(256f, 213f, 265.16f, 206.5f)
                quadTo(274.32f, 200f, 285f, 200f)
                lineTo(315f, 200f)
                quadTo(326.45f, 200f, 335.22f, 206.5f)
                quadTo(344f, 213f, 349f, 224f)
                lineTo(541f, 713f)
                quadTo(548f, 730f, 537.45f, 745f)
                quadTo(526.91f, 760f, 508.94f, 760f)
                quadTo(498f, 760f, 488.9f, 753.87f)
                quadTo(479.79f, 747.73f, 476f, 737f)
                lineTo(428f, 610f)
                lineTo(172f, 610f)
                close()
                moveTo(196f, 546f)
                lineTo(404f, 546f)
                lineTo(302f, 275f)
                lineTo(298f, 275f)
                lineTo(196f, 546f)
                close()
                moveTo(730f, 510f)
                lineTo(630f, 510f)
                quadTo(617.25f, 510f, 608.63f, 501.32f)
                quadTo(600f, 492.65f, 600f, 479.82f)
                quadTo(600f, 467f, 608.63f, 458.5f)
                quadTo(617.25f, 450f, 630f, 450f)
                lineTo(730f, 450f)
                lineTo(730f, 350f)
                quadTo(730f, 337.25f, 738.68f, 328.62f)
                quadTo(747.35f, 320f, 760.18f, 320f)
                quadTo(773f, 320f, 781.5f, 328.62f)
                quadTo(790f, 337.25f, 790f, 350f)
                lineTo(790f, 450f)
                lineTo(890f, 450f)
                quadTo(902.75f, 450f, 911.38f, 458.68f)
                quadTo(920f, 467.35f, 920f, 480.18f)
                quadTo(920f, 493f, 911.38f, 501.5f)
                quadTo(902.75f, 510f, 890f, 510f)
                lineTo(790f, 510f)
                lineTo(790f, 610f)
                quadTo(790f, 622.75f, 781.32f, 631.37f)
                quadTo(772.65f, 640f, 759.82f, 640f)
                quadTo(747f, 640f, 738.5f, 631.37f)
                quadTo(730f, 622.75f, 730f, 610f)
                lineTo(730f, 510f)
                close()
            }
        }.build()
        return _TextIncrease!!
    }

@Suppress("ObjectPropertyName")
private var _TextIncrease: ImageVector? = null
