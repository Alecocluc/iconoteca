package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Vacuum: ImageVector
    get() {
        if (_Vacuum != null) {
            return _Vacuum!!
        }
        _Vacuum = ImageVector.Builder(
            name = "Vacuum",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(73f, 847f)
                quadTo(40f, 814f, 40f, 766f)
                quadTo(40f, 718f, 73f, 685f)
                quadTo(106f, 652f, 154f, 652f)
                quadTo(202f, 652f, 235f, 685f)
                quadTo(268f, 718f, 268f, 766f)
                quadTo(268f, 814f, 235f, 847f)
                quadTo(202f, 880f, 154f, 880f)
                quadTo(106f, 880f, 73f, 847f)
                close()
                moveTo(193f, 805f)
                quadTo(208f, 790f, 208f, 766f)
                quadTo(208f, 742f, 193f, 727f)
                quadTo(178f, 712f, 154f, 712f)
                quadTo(130f, 712f, 115f, 727f)
                quadTo(100f, 742f, 100f, 766f)
                quadTo(100f, 790f, 115f, 805f)
                quadTo(130f, 820f, 154f, 820f)
                quadTo(178f, 820f, 193f, 805f)
                close()
                moveTo(288f, 880f)
                quadTo(299f, 867f, 307.5f, 850.5f)
                quadTo(316f, 834f, 320f, 820f)
                lineTo(434f, 820f)
                lineTo(434f, 520f)
                quadTo(434f, 482.46f, 407.27f, 455.73f)
                quadTo(380.54f, 429f, 343f, 429f)
                lineTo(142f, 429f)
                lineTo(142f, 592f)
                quadTo(128f, 592f, 111.5f, 596f)
                quadTo(95f, 600f, 82f, 607f)
                lineTo(82f, 369f)
                lineTo(207f, 369f)
                lineTo(207f, 216f)
                quadTo(207f, 144f, 259f, 92f)
                quadTo(311f, 40f, 383f, 40f)
                quadTo(439f, 40f, 483f, 69f)
                quadTo(527f, 98f, 548f, 149f)
                lineTo(826f, 820f)
                lineTo(920f, 820f)
                lineTo(920f, 880f)
                lineTo(654f, 880f)
                lineTo(654f, 820f)
                lineTo(764f, 820f)
                lineTo(489f, 174f)
                quadTo(474f, 139f, 447.5f, 119.5f)
                quadTo(421f, 100f, 383f, 100f)
                quadTo(335f, 100f, 301f, 134f)
                quadTo(267f, 168f, 267f, 216f)
                lineTo(267f, 369f)
                lineTo(343.16f, 369f)
                quadTo(406f, 369f, 450f, 413f)
                quadTo(494f, 457f, 494f, 520f)
                lineTo(494f, 880f)
                lineTo(288f, 880f)
                close()
                moveTo(288f, 624f)
                close()
            }
        }.build()
        return _Vacuum!!
    }

@Suppress("ObjectPropertyName")
private var _Vacuum: ImageVector? = null
