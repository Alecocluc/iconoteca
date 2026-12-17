package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Build: ImageVector
    get() {
        if (_Build != null) {
            return _Build!!
        }
        _Build = ImageVector.Builder(
            name = "Build",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(705f, 832f)
                lineTo(447f, 572f)
                quadTo(424f, 580f, 401f, 585f)
                quadTo(378f, 590f, 354f, 590f)
                quadTo(256.92f, 590f, 188.96f, 522.33f)
                quadTo(121f, 454.67f, 121f, 358f)
                quadTo(121f, 327f, 129.16f, 297.61f)
                quadTo(137.32f, 268.22f, 152f, 242f)
                lineTo(297f, 387f)
                lineTo(389f, 301f)
                lineTo(240f, 152f)
                quadTo(265.91f, 136.84f, 294.96f, 128.42f)
                quadTo(324f, 120f, 354f, 120f)
                quadTo(453.17f, 120f, 522.58f, 189.42f)
                quadTo(592f, 258.83f, 592f, 358f)
                quadTo(592f, 382f, 587f, 405f)
                quadTo(582f, 428f, 574f, 451f)
                lineTo(833f, 709f)
                quadTo(844f, 719.96f, 844f, 735.48f)
                quadTo(844f, 751f, 833f, 762f)
                lineTo(757f, 832f)
                quadTo(746.3f, 843f, 731.15f, 843f)
                quadTo(716f, 843f, 705f, 832f)
                close()
                moveTo(733f, 775f)
                lineTo(773f, 735f)
                lineTo(500f, 462f)
                quadTo(516f, 441f, 524f, 412.5f)
                quadTo(532f, 384f, 532f, 358f)
                quadTo(532f, 283f, 476.5f, 231f)
                quadTo(421f, 179f, 350f, 178f)
                lineTo(452f, 282f)
                quadTo(461f, 291f, 460.5f, 303.5f)
                quadTo(460f, 316f, 451f, 325f)
                lineTo(318f, 450f)
                quadTo(308.73f, 458f, 296.36f, 458f)
                quadTo(284f, 458f, 276f, 450f)
                lineTo(178f, 353f)
                quadTo(181f, 430f, 232.67f, 480f)
                quadTo(284.34f, 530f, 354f, 530f)
                quadTo(379f, 530f, 407f, 522f)
                quadTo(435f, 514f, 456f, 498f)
                lineTo(733f, 775f)
                close()
                moveTo(476f, 476f)
                close()
            }
        }.build()
        return _Build!!
    }

@Suppress("ObjectPropertyName")
private var _Build: ImageVector? = null
