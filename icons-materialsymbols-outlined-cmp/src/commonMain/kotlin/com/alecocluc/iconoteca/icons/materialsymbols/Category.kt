package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Category: ImageVector
    get() {
        if (_Category != null) {
            return _Category!!
        }
        _Category = ImageVector.Builder(
            name = "Category",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261f, 434f)
                lineTo(481f, 80f)
                lineTo(701f, 434f)
                lineTo(261f, 434f)
                close()
                moveTo(706f, 880f)
                quadTo(632f, 880f, 582f, 830f)
                quadTo(532f, 780f, 532f, 706f)
                quadTo(532f, 632f, 582f, 582f)
                quadTo(632f, 532f, 706f, 532f)
                quadTo(780f, 532f, 830f, 582f)
                quadTo(880f, 632f, 880f, 706f)
                quadTo(880f, 780f, 830f, 830f)
                quadTo(780f, 880f, 706f, 880f)
                close()
                moveTo(120f, 855f)
                lineTo(120f, 551f)
                lineTo(424f, 551f)
                lineTo(424f, 855f)
                lineTo(120f, 855f)
                close()
                moveTo(706.08f, 820f)
                quadTo(754f, 820f, 787f, 786.92f)
                quadTo(820f, 753.83f, 820f, 705.92f)
                quadTo(820f, 658f, 786.92f, 625f)
                quadTo(753.83f, 592f, 705.92f, 592f)
                quadTo(658f, 592f, 625f, 625.08f)
                quadTo(592f, 658.17f, 592f, 706.08f)
                quadTo(592f, 754f, 625.08f, 787f)
                quadTo(658.17f, 820f, 706.08f, 820f)
                close()
                moveTo(180f, 795f)
                lineTo(364f, 795f)
                lineTo(364f, 611f)
                lineTo(180f, 611f)
                lineTo(180f, 795f)
                close()
                moveTo(369f, 374f)
                lineTo(593f, 374f)
                lineTo(481f, 193f)
                lineTo(369f, 374f)
                close()
                moveTo(481f, 374f)
                close()
                moveTo(364f, 611f)
                close()
                moveTo(706f, 706f)
                close()
            }
        }.build()
        return _Category!!
    }

@Suppress("ObjectPropertyName")
private var _Category: ImageVector? = null
