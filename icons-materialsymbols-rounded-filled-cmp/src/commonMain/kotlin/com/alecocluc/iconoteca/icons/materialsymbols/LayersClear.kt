package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LayersClear: ImageVector
    get() {
        if (_LayersClear != null) {
            return _LayersClear!!
        }
        _LayersClear = ImageVector.Builder(
            name = "LayersClear",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(779f, 351f)
                quadTo(802f, 369f, 802f, 398f)
                quadTo(802f, 427f, 779f, 445f)
                lineTo(671f, 529f)
                quadTo(662f, 536f, 650.5f, 535f)
                quadTo(639f, 534f, 631f, 526f)
                lineTo(359f, 254f)
                quadTo(349f, 244f, 350f, 230.5f)
                quadTo(351f, 217f, 362f, 209f)
                lineTo(443f, 146f)
                quadTo(460f, 133f, 480f, 133.5f)
                quadTo(500f, 134f, 517f, 147f)
                lineTo(779f, 351f)
                close()
                moveTo(809f, 873f)
                lineTo(641f, 705f)
                lineTo(517f, 801f)
                quadTo(500f, 814f, 480f, 814f)
                quadTo(460f, 814f, 443f, 801f)
                lineTo(151f, 574f)
                quadTo(139f, 565f, 139.5f, 550.5f)
                quadTo(140f, 536f, 152f, 527f)
                quadTo(160f, 521f, 170f, 521f)
                quadTo(180f, 521f, 188f, 527f)
                lineTo(480f, 754f)
                lineTo(598f, 662f)
                lineTo(543f, 607f)
                lineTo(571f, 607f)
                lineTo(517f, 649f)
                quadTo(500f, 662f, 480f, 662f)
                quadTo(460f, 662f, 443f, 649f)
                lineTo(181f, 445f)
                quadTo(158f, 427f, 158f, 398f)
                quadTo(158f, 369f, 181f, 351f)
                lineTo(240f, 304f)
                lineTo(95f, 159f)
                quadTo(86f, 150f, 86f, 138f)
                quadTo(86f, 126f, 95f, 117f)
                quadTo(104f, 108f, 116.5f, 108f)
                quadTo(129f, 108f, 138f, 117f)
                lineTo(852f, 831f)
                quadTo(861f, 840f, 861f, 852f)
                quadTo(861f, 864f, 852f, 873f)
                quadTo(843f, 882f, 830.5f, 882f)
                quadTo(818f, 882f, 809f, 873f)
                close()
                moveTo(808f, 527f)
                quadTo(820f, 536f, 820f, 550.5f)
                quadTo(820f, 565f, 809f, 574f)
                lineTo(757f, 615f)
                quadTo(748f, 622f, 736.5f, 621f)
                quadTo(725f, 620f, 717f, 612f)
                quadTo(707f, 602f, 708f, 588.5f)
                quadTo(709f, 575f, 720f, 567f)
                lineTo(772f, 527f)
                quadTo(780f, 521f, 790f, 521f)
                quadTo(800f, 521f, 808f, 527f)
                close()
            }
        }.build()
        return _LayersClear!!
    }

@Suppress("ObjectPropertyName")
private var _LayersClear: ImageVector? = null
