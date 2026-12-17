package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddTask: ImageVector
    get() {
        if (_AddTask != null) {
            return _AddTask!!
        }
        _AddTask = ImageVector.Builder(
            name = "AddTask",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 396f, 110.5f, 323f)
                quadTo(141f, 250f, 195f, 196f)
                quadTo(249f, 142f, 322f, 111f)
                quadTo(395f, 80f, 480f, 80f)
                quadTo(555f, 80f, 620f, 104f)
                quadTo(685f, 128f, 737f, 170f)
                lineTo(694f, 213f)
                quadTo(650f, 178f, 596f, 159f)
                quadTo(542f, 140f, 480f, 140f)
                quadTo(335f, 140f, 237.5f, 237.5f)
                quadTo(140f, 335f, 140f, 480f)
                quadTo(140f, 625f, 237.5f, 722.5f)
                quadTo(335f, 820f, 480f, 820f)
                quadTo(517f, 820f, 551.5f, 813f)
                quadTo(586f, 806f, 618f, 792f)
                lineTo(663f, 838f)
                quadTo(622f, 858f, 576f, 869f)
                quadTo(530f, 880f, 480f, 880f)
                close()
                moveTo(770f, 790f)
                lineTo(770f, 670f)
                lineTo(650f, 670f)
                lineTo(650f, 610f)
                lineTo(770f, 610f)
                lineTo(770f, 490f)
                lineTo(830f, 490f)
                lineTo(830f, 610f)
                lineTo(950f, 610f)
                lineTo(950f, 670f)
                lineTo(830f, 670f)
                lineTo(830f, 790f)
                lineTo(770f, 790f)
                close()
                moveTo(421f, 662f)
                lineTo(256f, 496f)
                lineTo(301f, 451f)
                lineTo(421f, 571f)
                lineTo(835f, 157f)
                lineTo(881f, 202f)
                lineTo(421f, 662f)
                close()
            }
        }.build()
        return _AddTask!!
    }

@Suppress("ObjectPropertyName")
private var _AddTask: ImageVector? = null
