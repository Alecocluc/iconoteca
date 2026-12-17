package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SettingsOverscan: ImageVector
    get() {
        if (_SettingsOverscan != null) {
            return _SettingsOverscan!!
        }
        _SettingsOverscan = ImageVector.Builder(
            name = "SettingsOverscan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(263f, 424f)
                quadTo(263f, 418.75f, 258.5f, 416.87f)
                quadTo(254f, 415f, 250f, 419f)
                lineTo(199f, 469f)
                quadTo(194f, 473.64f, 194f, 479.82f)
                quadTo(194f, 486f, 199f, 491f)
                lineTo(250f, 541f)
                quadTo(254f, 545f, 258.5f, 543.12f)
                quadTo(263f, 541.25f, 263f, 536f)
                lineTo(263f, 424f)
                close()
                moveTo(536f, 616f)
                lineTo(425f, 616f)
                quadTo(420f, 616f, 417.5f, 620.5f)
                quadTo(415f, 625f, 419f, 629f)
                lineTo(469f, 680f)
                quadTo(473.64f, 685f, 479.82f, 685f)
                quadTo(486f, 685f, 491f, 680f)
                lineTo(541f, 629f)
                quadTo(545f, 625f, 543.13f, 620.5f)
                quadTo(541.25f, 616f, 536f, 616f)
                close()
                moveTo(536f, 344f)
                quadTo(541.25f, 344f, 543.13f, 339.5f)
                quadTo(545f, 335f, 541f, 331f)
                lineTo(491f, 281f)
                quadTo(486.36f, 276f, 480.18f, 276f)
                quadTo(474f, 276f, 469f, 281f)
                lineTo(420f, 331f)
                quadTo(416f, 335f, 417.88f, 339.5f)
                quadTo(419.75f, 344f, 425f, 344f)
                lineTo(536f, 344f)
                close()
                moveTo(699f, 424f)
                lineTo(699f, 537f)
                quadTo(699f, 542.25f, 703.5f, 544.12f)
                quadTo(708f, 546f, 712f, 542f)
                lineTo(762f, 492f)
                quadTo(767f, 487f, 767.5f, 481f)
                quadTo(768f, 475f, 763f, 470f)
                lineTo(712f, 419f)
                quadTo(708f, 415f, 703.5f, 416.87f)
                quadTo(699f, 418.75f, 699f, 424f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _SettingsOverscan!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsOverscan: ImageVector? = null
