package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FolderInfo: ImageVector
    get() {
        if (_FolderInfo != null) {
            return _FolderInfo!!
        }
        _FolderInfo = ImageVector.Builder(
            name = "FolderInfo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 522f)
                quadTo(844f, 479f, 793.5f, 455f)
                quadTo(743f, 431f, 686f, 431f)
                quadTo(580.39f, 431f, 506.2f, 505.49f)
                quadTo(432f, 579.98f, 432f, 686f)
                quadTo(432f, 716f, 438.5f, 745f)
                quadTo(445f, 774f, 459f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(548.5f, 823.5f)
                quadTo(492f, 767f, 492f, 686f)
                quadTo(492f, 605f, 548.5f, 548.5f)
                quadTo(605f, 492f, 686f, 492f)
                quadTo(767f, 492f, 823.5f, 548.5f)
                quadTo(880f, 605f, 880f, 686f)
                quadTo(880f, 767f, 823.5f, 823.5f)
                quadTo(767f, 880f, 686f, 880f)
                quadTo(605f, 880f, 548.5f, 823.5f)
                close()
                moveTo(666f, 806f)
                lineTo(706f, 806f)
                lineTo(706f, 646f)
                lineTo(666f, 646f)
                lineTo(666f, 806f)
                close()
                moveTo(700f, 600f)
                quadTo(706f, 594f, 706f, 586f)
                quadTo(706f, 578f, 700f, 572f)
                quadTo(694f, 566f, 686f, 566f)
                quadTo(678f, 566f, 672f, 572f)
                quadTo(666f, 578f, 666f, 586f)
                quadTo(666f, 594f, 672f, 600f)
                quadTo(678f, 606f, 686f, 606f)
                quadTo(694f, 606f, 700f, 600f)
                close()
            }
        }.build()
        return _FolderInfo!!
    }

@Suppress("ObjectPropertyName")
private var _FolderInfo: ImageVector? = null
