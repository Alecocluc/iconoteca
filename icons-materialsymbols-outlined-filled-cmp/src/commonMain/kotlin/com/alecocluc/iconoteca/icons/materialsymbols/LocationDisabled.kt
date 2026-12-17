package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LocationDisabled: ImageVector
    get() {
        if (_LocationDisabled != null) {
            return _LocationDisabled!!
        }
        _LocationDisabled = ImageVector.Builder(
            name = "LocationDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(775f, 696f)
                lineTo(731f, 652f)
                quadTo(755f, 617f, 769.5f, 573.5f)
                quadTo(784f, 530f, 784f, 482f)
                quadTo(784f, 357f, 694.5f, 267.5f)
                quadTo(605f, 178f, 480f, 178f)
                quadTo(434f, 178f, 388.5f, 192.5f)
                quadTo(343f, 207f, 310f, 231f)
                lineTo(267f, 188f)
                quadTo(303f, 158f, 352.5f, 141f)
                quadTo(402f, 124f, 450f, 119f)
                lineTo(450f, 44f)
                lineTo(510f, 44f)
                lineTo(510f, 119f)
                quadTo(647f, 133f, 738f, 224f)
                quadTo(829f, 315f, 843f, 452f)
                lineTo(918f, 452f)
                lineTo(918f, 512f)
                lineTo(843f, 512f)
                quadTo(838f, 559f, 822f, 605.5f)
                quadTo(806f, 652f, 775f, 696f)
                close()
                moveTo(450f, 920f)
                lineTo(450f, 845f)
                quadTo(313f, 831f, 222f, 740f)
                quadTo(131f, 649f, 117f, 512f)
                lineTo(42f, 512f)
                lineTo(42f, 452f)
                lineTo(117f, 452f)
                quadTo(123f, 401f, 138.5f, 356.5f)
                quadTo(154f, 312f, 181f, 273f)
                lineTo(54f, 146f)
                lineTo(97f, 103f)
                lineTo(859f, 865f)
                lineTo(816f, 908f)
                lineTo(688f, 780f)
                quadTo(648f, 809f, 604.5f, 824f)
                quadTo(561f, 839f, 510f, 845f)
                lineTo(510f, 920f)
                lineTo(450f, 920f)
                close()
                moveTo(480f, 786f)
                quadTo(525f, 786f, 566f, 773.5f)
                quadTo(607f, 761f, 644f, 737f)
                lineTo(225f, 318f)
                quadTo(202f, 353f, 189f, 393.5f)
                quadTo(176f, 434f, 176f, 482f)
                quadTo(176f, 607f, 265.5f, 696.5f)
                quadTo(355f, 786f, 480f, 786f)
                close()
            }
        }.build()
        return _LocationDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _LocationDisabled: ImageVector? = null
