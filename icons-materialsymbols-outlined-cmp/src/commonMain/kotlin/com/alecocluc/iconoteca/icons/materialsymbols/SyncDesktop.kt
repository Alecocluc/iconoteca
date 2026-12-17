package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SyncDesktop: ImageVector
    get() {
        if (_SyncDesktop != null) {
            return _SyncDesktop!!
        }
        _SyncDesktop = ImageVector.Builder(
            name = "SyncDesktop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(736f, 440f)
                quadTo(725f, 389f, 698f, 346.5f)
                quadTo(671f, 304f, 626f, 266f)
                lineTo(626f, 390f)
                lineTo(566f, 390f)
                lineTo(566f, 160f)
                lineTo(796f, 160f)
                lineTo(796f, 220f)
                lineTo(665f, 220f)
                quadTo(714f, 261f, 751.5f, 320.5f)
                quadTo(789f, 380f, 797f, 440f)
                lineTo(736f, 440f)
                close()
                moveTo(577f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 580f)
                lineTo(577f, 580f)
                lineTo(577f, 700f)
                close()
                moveTo(567f, 760f)
                quadTo(546.17f, 760f, 531.58f, 745.42f)
                quadTo(517f, 730.83f, 517f, 710f)
                lineTo(517f, 570f)
                quadTo(517f, 549.17f, 531.58f, 534.58f)
                quadTo(546.17f, 520f, 567f, 520f)
                lineTo(830f, 520f)
                quadTo(850.83f, 520f, 865.42f, 534.58f)
                quadTo(880f, 549.17f, 880f, 570f)
                lineTo(880f, 710f)
                quadTo(880f, 730.83f, 865.42f, 745.42f)
                quadTo(850.83f, 760f, 830f, 760f)
                lineTo(567f, 760f)
                close()
                moveTo(167f, 800f)
                lineTo(167f, 740f)
                lineTo(297f, 740f)
                quadTo(233f, 692f, 196.5f, 631.5f)
                quadTo(160f, 571f, 160f, 483f)
                quadTo(160f, 383f, 219f, 296.5f)
                quadTo(278f, 210f, 387f, 176f)
                lineTo(387f, 238f)
                quadTo(316f, 264f, 268f, 331.01f)
                quadTo(220f, 398.01f, 220f, 483f)
                quadTo(220f, 546.68f, 247.5f, 600.34f)
                quadTo(275f, 654f, 337f, 694f)
                lineTo(337f, 570f)
                lineTo(397f, 570f)
                lineTo(397f, 800f)
                lineTo(167f, 800f)
                close()
                moveTo(477f, 880f)
                lineTo(477f, 820f)
                lineTo(920f, 820f)
                lineTo(920f, 880f)
                lineTo(477f, 880f)
                close()
                moveTo(577f, 700f)
                lineTo(577f, 580f)
                lineTo(577f, 700f)
                close()
            }
        }.build()
        return _SyncDesktop!!
    }

@Suppress("ObjectPropertyName")
private var _SyncDesktop: ImageVector? = null
