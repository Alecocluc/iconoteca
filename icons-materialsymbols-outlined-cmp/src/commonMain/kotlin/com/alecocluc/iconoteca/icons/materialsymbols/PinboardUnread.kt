package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PinboardUnread: ImageVector
    get() {
        if (_PinboardUnread != null) {
            return _PinboardUnread!!
        }
        _PinboardUnread = ImageVector.Builder(
            name = "PinboardUnread",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(254f, 880f)
                lineTo(224f, 850f)
                lineTo(224f, 677f)
                lineTo(80f, 677f)
                lineTo(80f, 609f)
                lineTo(142f, 498f)
                lineTo(142f, 386f)
                lineTo(80f, 386f)
                lineTo(80f, 326f)
                lineTo(428f, 326f)
                lineTo(428f, 386f)
                lineTo(366f, 386f)
                lineTo(366f, 498f)
                lineTo(428f, 609f)
                lineTo(428f, 677f)
                lineTo(284f, 677f)
                lineTo(284f, 850f)
                lineTo(254f, 880f)
                close()
                moveTo(144f, 617f)
                lineTo(363f, 617f)
                lineTo(306f, 515f)
                lineTo(306f, 386f)
                lineTo(202f, 386f)
                lineTo(202f, 515f)
                lineTo(144f, 617f)
                close()
                moveTo(254f, 617f)
                close()
                moveTo(652f, 267.88f)
                quadTo(620f, 235.76f, 620f, 189.88f)
                quadTo(620f, 144f, 652.12f, 112f)
                quadTo(684.24f, 80f, 730.12f, 80f)
                quadTo(776f, 80f, 808f, 112.12f)
                quadTo(840f, 144.24f, 840f, 190.12f)
                quadTo(840f, 236f, 807.88f, 268f)
                quadTo(775.76f, 300f, 729.88f, 300f)
                quadTo(684f, 300f, 652f, 267.88f)
                close()
                moveTo(542f, 220f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(542f, 160f)
                quadTo(540f, 168f, 540f, 174.95f)
                lineTo(540f, 205f)
                quadTo(540f, 212f, 542f, 220f)
                close()
                moveTo(820f, 800f)
                lineTo(491f, 800f)
                lineTo(491f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 357f)
                quadTo(837f, 347f, 852.36f, 334.38f)
                quadTo(867.71f, 321.77f, 880f, 306f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                close()
            }
        }.build()
        return _PinboardUnread!!
    }

@Suppress("ObjectPropertyName")
private var _PinboardUnread: ImageVector? = null
