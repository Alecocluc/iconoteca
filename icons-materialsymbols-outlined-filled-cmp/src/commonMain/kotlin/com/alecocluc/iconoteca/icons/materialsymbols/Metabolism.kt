package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Metabolism: ImageVector
    get() {
        if (_Metabolism != null) {
            return _Metabolism!!
        }
        _Metabolism = ImageVector.Builder(
            name = "Metabolism",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(399f, 713f)
                lineTo(399f, 573f)
                lineTo(340f, 573f)
                lineTo(340f, 430f)
                quadTo(340f, 409f, 368.5f, 396f)
                quadTo(397f, 383f, 443f, 383f)
                quadTo(489f, 383f, 517.5f, 396f)
                quadTo(546f, 409f, 546f, 430f)
                lineTo(546f, 573f)
                lineTo(487f, 573f)
                lineTo(487f, 713f)
                lineTo(399f, 713f)
                close()
                moveTo(404.5f, 338.5f)
                quadTo(389f, 323f, 389f, 300f)
                quadTo(389f, 277f, 404.5f, 261.5f)
                quadTo(420f, 246f, 443f, 246f)
                quadTo(466f, 246f, 481.5f, 261.5f)
                quadTo(497f, 277f, 497f, 300f)
                quadTo(497f, 323f, 481.5f, 338.5f)
                quadTo(466f, 354f, 443f, 354f)
                quadTo(420f, 354f, 404.5f, 338.5f)
                close()
                moveTo(443f, 844f)
                quadTo(291f, 844f, 185f, 738f)
                quadTo(79f, 632f, 79f, 480f)
                quadTo(79f, 404f, 107.5f, 338f)
                quadTo(136f, 272f, 185.5f, 222.5f)
                quadTo(235f, 173f, 301f, 144.5f)
                quadTo(367f, 116f, 443f, 116f)
                quadTo(519f, 116f, 585f, 144.5f)
                quadTo(651f, 173f, 700.5f, 222.5f)
                quadTo(750f, 272f, 778.5f, 338f)
                quadTo(807f, 404f, 807f, 480f)
                lineTo(807f, 498f)
                lineTo(877f, 428f)
                lineTo(919f, 470f)
                lineTo(777f, 612f)
                lineTo(635f, 470f)
                lineTo(677f, 428f)
                lineTo(747f, 498f)
                lineTo(747f, 480f)
                quadTo(747f, 355f, 657.5f, 265.5f)
                quadTo(568f, 176f, 443f, 176f)
                quadTo(318f, 176f, 228.5f, 265.5f)
                quadTo(139f, 355f, 139f, 480f)
                quadTo(139f, 605f, 228.5f, 694.5f)
                quadTo(318f, 784f, 443f, 784f)
                quadTo(500f, 784f, 553.5f, 762.5f)
                quadTo(607f, 741f, 647f, 704f)
                lineTo(690f, 747f)
                quadTo(642f, 792f, 577f, 818f)
                quadTo(512f, 844f, 443f, 844f)
                close()
            }
        }.build()
        return _Metabolism!!
    }

@Suppress("ObjectPropertyName")
private var _Metabolism: ImageVector? = null
