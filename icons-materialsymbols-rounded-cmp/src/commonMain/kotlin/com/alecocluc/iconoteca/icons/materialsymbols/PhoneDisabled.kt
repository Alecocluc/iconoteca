package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PhoneDisabled: ImageVector
    get() {
        if (_PhoneDisabled != null) {
            return _PhoneDisabled!!
        }
        _PhoneDisabled = ImageVector.Builder(
            name = "PhoneDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(792f, 882f)
                lineTo(578f, 669f)
                quadTo(471f, 756f, 366.5f, 798f)
                quadTo(262f, 840f, 165f, 840f)
                quadTo(142f, 840f, 131f, 827.5f)
                quadTo(120f, 815f, 120f, 795f)
                lineTo(120f, 660f)
                quadTo(120f, 644f, 130f, 632f)
                quadTo(140f, 620f, 155f, 617f)
                lineTo(274f, 591f)
                quadTo(287f, 588f, 300f, 592.5f)
                quadTo(313f, 597f, 323f, 608f)
                lineTo(418f, 706f)
                quadTo(447f, 692f, 478.5f, 669f)
                quadTo(510f, 646f, 535f, 626f)
                lineTo(85f, 175f)
                quadTo(76f, 166f, 76f, 154f)
                quadTo(76f, 142f, 85f, 133f)
                quadTo(94f, 124f, 107.22f, 124f)
                quadTo(120.44f, 124f, 129f, 133f)
                lineTo(835f, 840f)
                quadTo(844f, 849f, 843.5f, 861f)
                quadTo(843f, 873f, 834f, 881.5f)
                quadTo(825f, 890f, 813f, 890.5f)
                quadTo(801f, 891f, 792f, 882f)
                close()
                moveTo(362f, 735f)
                lineTo(283f, 652f)
                lineTo(180f, 673f)
                lineTo(180f, 780f)
                quadTo(225f, 778f, 273f, 766f)
                quadTo(321f, 754f, 362f, 735f)
                close()
                moveTo(663f, 583f)
                lineTo(620f, 540f)
                quadTo(641f, 515f, 662.5f, 484f)
                quadTo(684f, 453f, 701f, 427f)
                lineTo(601.23f, 326.23f)
                quadTo(593f, 318f, 590f, 306.5f)
                quadTo(587f, 295f, 590f, 281f)
                lineTo(617f, 155f)
                quadTo(620f, 139f, 630.5f, 129.5f)
                quadTo(641f, 120f, 655f, 120f)
                lineTo(795f, 120f)
                quadTo(814.29f, 120f, 827.14f, 132.86f)
                quadTo(840f, 145.71f, 840f, 165f)
                quadTo(840f, 267f, 792f, 379.5f)
                quadTo(744f, 492f, 663f, 583f)
                close()
                moveTo(731f, 372f)
                quadTo(757f, 312f, 769f, 265.5f)
                quadTo(781f, 219f, 780f, 180f)
                lineTo(673f, 180f)
                lineTo(650f, 290f)
                lineTo(731f, 372f)
                close()
                moveTo(731f, 372f)
                close()
                moveTo(362f, 735f)
                close()
            }
        }.build()
        return _PhoneDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDisabled: ImageVector? = null
