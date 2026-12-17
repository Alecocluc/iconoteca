package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ThumbsUpDown: ImageVector
    get() {
        if (_ThumbsUpDown != null) {
            return _ThumbsUpDown!!
        }
        _ThumbsUpDown = ImageVector.Builder(
            name = "ThumbsUpDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60f, 560f)
                quadTo(36f, 560f, 18f, 542f)
                quadTo(0f, 524f, 0f, 500f)
                lineTo(0f, 230f)
                quadTo(0f, 220f, 3f, 212f)
                quadTo(6f, 204f, 14f, 195f)
                lineTo(159f, 50f)
                quadTo(166f, 43f, 174.5f, 39.5f)
                quadTo(183f, 36f, 191f, 36f)
                quadTo(211f, 36f, 225.5f, 51.5f)
                quadTo(240f, 67f, 235f, 90f)
                lineTo(214f, 200f)
                lineTo(430f, 200f)
                quadTo(451f, 200f, 465.5f, 214.5f)
                quadTo(480f, 229f, 480f, 250f)
                lineTo(480f, 289f)
                quadTo(480f, 296f, 479f, 301.5f)
                quadTo(478f, 307f, 477f, 309f)
                lineTo(384f, 529f)
                quadTo(378f, 544f, 364.5f, 552f)
                quadTo(351f, 560f, 330f, 560f)
                lineTo(60f, 560f)
                close()
                moveTo(530f, 760f)
                quadTo(509f, 760f, 494.5f, 745.5f)
                quadTo(480f, 731f, 480f, 710f)
                lineTo(480f, 671f)
                quadTo(480f, 664f, 481f, 658.5f)
                quadTo(482f, 653f, 483f, 651f)
                lineTo(576f, 431f)
                quadTo(582f, 416f, 595.5f, 408f)
                quadTo(609f, 400f, 630f, 400f)
                lineTo(900f, 400f)
                quadTo(924f, 400f, 942f, 418f)
                quadTo(960f, 436f, 960f, 460f)
                lineTo(960f, 730f)
                quadTo(960f, 740f, 957f, 748f)
                quadTo(954f, 756f, 946f, 765f)
                lineTo(801f, 910f)
                quadTo(794f, 917f, 785.5f, 920.5f)
                quadTo(777f, 924f, 769f, 924f)
                quadTo(749f, 924f, 734.5f, 908.5f)
                quadTo(720f, 893f, 725f, 870f)
                lineTo(746f, 760f)
                lineTo(530f, 760f)
                close()
            }
        }.build()
        return _ThumbsUpDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsUpDown: ImageVector? = null
