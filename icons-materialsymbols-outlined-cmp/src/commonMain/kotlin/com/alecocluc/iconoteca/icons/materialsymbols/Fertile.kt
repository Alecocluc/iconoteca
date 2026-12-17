package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Fertile: ImageVector
    get() {
        if (_Fertile != null) {
            return _Fertile!!
        }
        _Fertile = ImageVector.Builder(
            name = "Fertile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                lineTo(80f, 100f)
                lineTo(321f, 281f)
                quadTo(352f, 234f, 391.5f, 184f)
                quadTo(431f, 134f, 480f, 80f)
                quadTo(525f, 130f, 566f, 181.5f)
                quadTo(607f, 233f, 638f, 281f)
                lineTo(880f, 100f)
                lineTo(880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(721f, 721.19f)
                quadTo(820f, 622.37f, 820f, 480f)
                lineTo(820f, 220f)
                lineTo(622f, 368f)
                quadTo(583f, 305f, 552.5f, 262.5f)
                quadTo(522f, 220f, 480f, 169f)
                quadTo(438f, 220f, 406.5f, 263.5f)
                quadTo(375f, 307f, 338f, 368f)
                lineTo(140f, 220f)
                lineTo(140f, 480f)
                quadTo(140f, 622.37f, 239f, 721.19f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721.19f)
                close()
                moveTo(480f, 494f)
                close()
            }
        }.build()
        return _Fertile!!
    }

@Suppress("ObjectPropertyName")
private var _Fertile: ImageVector? = null
