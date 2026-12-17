package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Approval: ImageVector
    get() {
        if (_Approval != null) {
            return _Approval!!
        }
        _Approval = ImageVector.Builder(
            name = "Approval",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                lineTo(160f, 620f)
                quadTo(160f, 596f, 178f, 578f)
                quadTo(196f, 560f, 220f, 560f)
                lineTo(740f, 560f)
                quadTo(764f, 560f, 782f, 578f)
                quadTo(800f, 596f, 800f, 620f)
                lineTo(800f, 820f)
                quadTo(800f, 845f, 782.5f, 862.5f)
                quadTo(765f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(270f, 720f)
                lineTo(690f, 720f)
                quadTo(711f, 720f, 725.5f, 705.5f)
                quadTo(740f, 691f, 740f, 670f)
                quadTo(740f, 649f, 725.5f, 634.5f)
                quadTo(711f, 620f, 690f, 620f)
                lineTo(270f, 620f)
                quadTo(249f, 620f, 234.5f, 634.5f)
                quadTo(220f, 649f, 220f, 670f)
                quadTo(220f, 691f, 234.5f, 705.5f)
                quadTo(249f, 720f, 270f, 720f)
                close()
                moveTo(456f, 526f)
                lineTo(295f, 300f)
                quadTo(288f, 290f, 285.5f, 279f)
                quadTo(283f, 268f, 285f, 256f)
                quadTo(297f, 180f, 348f, 130f)
                quadTo(399f, 80f, 480f, 80f)
                quadTo(561f, 80f, 612f, 130f)
                quadTo(663f, 180f, 675f, 256f)
                quadTo(677f, 268f, 674.5f, 279f)
                quadTo(672f, 290f, 665f, 300f)
                lineTo(504f, 526f)
                quadTo(495f, 539f, 480f, 539f)
                quadTo(465f, 539f, 456f, 526f)
                close()
            }
        }.build()
        return _Approval!!
    }

@Suppress("ObjectPropertyName")
private var _Approval: ImageVector? = null
