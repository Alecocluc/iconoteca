package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SettingsHeart: ImageVector
    get() {
        if (_SettingsHeart != null) {
            return _SettingsHeart!!
        }
        _SettingsHeart = ImageVector.Builder(
            name = "SettingsHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(482f, 640f)
                lineTo(622f, 500f)
                quadTo(639f, 483f, 644f, 458.5f)
                quadTo(649f, 434f, 639f, 411f)
                quadTo(629f, 388f, 609f, 374f)
                quadTo(589f, 360f, 564f, 360f)
                quadTo(539f, 360f, 519f, 375.5f)
                quadTo(499f, 391f, 482f, 408f)
                quadTo(464f, 391f, 444.5f, 375.5f)
                quadTo(425f, 360f, 400f, 360f)
                quadTo(375f, 360f, 354.5f, 373.5f)
                quadTo(334f, 387f, 324f, 410f)
                quadTo(314f, 433f, 319.5f, 457.5f)
                quadTo(325f, 482f, 342f, 500f)
                lineTo(482f, 640f)
                close()
                moveTo(388f, 880f)
                lineTo(368f, 754f)
                quadTo(349f, 747f, 328f, 735f)
                quadTo(307f, 723f, 291f, 710f)
                lineTo(173f, 764f)
                lineTo(80f, 600f)
                lineTo(188f, 521f)
                quadTo(186f, 512f, 185.5f, 500.5f)
                quadTo(185f, 489f, 185f, 480f)
                quadTo(185f, 471f, 185.5f, 459.5f)
                quadTo(186f, 448f, 188f, 439f)
                lineTo(80f, 360f)
                lineTo(173f, 196f)
                lineTo(291f, 250f)
                quadTo(307f, 237f, 328f, 225f)
                quadTo(349f, 213f, 368f, 207f)
                lineTo(388f, 80f)
                lineTo(572f, 80f)
                lineTo(592f, 206f)
                quadTo(611f, 213f, 632.5f, 224.5f)
                quadTo(654f, 236f, 669f, 250f)
                lineTo(787f, 196f)
                lineTo(880f, 360f)
                lineTo(772f, 437f)
                quadTo(774f, 447f, 774.5f, 458.5f)
                quadTo(775f, 470f, 775f, 480f)
                quadTo(775f, 490f, 774.5f, 501f)
                quadTo(774f, 512f, 772f, 522f)
                lineTo(880f, 600f)
                lineTo(787f, 764f)
                lineTo(669f, 710f)
                quadTo(653f, 723f, 632.5f, 735.5f)
                quadTo(612f, 748f, 592f, 754f)
                lineTo(572f, 880f)
                lineTo(388f, 880f)
                close()
            }
        }.build()
        return _SettingsHeart!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsHeart: ImageVector? = null
