package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Vacuum: ImageVector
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
                moveTo(192.5f, 804.5f)
                quadTo(208f, 789f, 208f, 766f)
                quadTo(208f, 743f, 192.5f, 727.5f)
                quadTo(177f, 712f, 154f, 712f)
                quadTo(131f, 712f, 115.5f, 727.5f)
                quadTo(100f, 743f, 100f, 766f)
                quadTo(100f, 789f, 115.5f, 804.5f)
                quadTo(131f, 820f, 154f, 820f)
                quadTo(177f, 820f, 192.5f, 804.5f)
                close()
                moveTo(288f, 880f)
                quadTo(308f, 856f, 318f, 826.5f)
                quadTo(328f, 797f, 328f, 766f)
                quadTo(328f, 694f, 277f, 643f)
                quadTo(226f, 592f, 154f, 592f)
                quadTo(135f, 592f, 117f, 595f)
                quadTo(99f, 598f, 82f, 607f)
                lineTo(82f, 369f)
                lineTo(207f, 369f)
                lineTo(207f, 216f)
                quadTo(207f, 143f, 258.5f, 91.5f)
                quadTo(310f, 40f, 383f, 40f)
                quadTo(437f, 40f, 482.5f, 69f)
                quadTo(528f, 98f, 548f, 149f)
                lineTo(826f, 820f)
                lineTo(920f, 820f)
                lineTo(920f, 880f)
                lineTo(654f, 880f)
                lineTo(654f, 820f)
                lineTo(764f, 820f)
                lineTo(489f, 174f)
                quadTo(475f, 142f, 446.5f, 121f)
                quadTo(418f, 100f, 383f, 100f)
                quadTo(335f, 100f, 301f, 134f)
                quadTo(267f, 168f, 267f, 216f)
                lineTo(267f, 369f)
                lineTo(343f, 369f)
                quadTo(406f, 369f, 450f, 413f)
                quadTo(494f, 457f, 494f, 520f)
                lineTo(494f, 880f)
                lineTo(288f, 880f)
                close()
            }
        }.build()
        return _Vacuum!!
    }

@Suppress("ObjectPropertyName")
private var _Vacuum: ImageVector? = null
