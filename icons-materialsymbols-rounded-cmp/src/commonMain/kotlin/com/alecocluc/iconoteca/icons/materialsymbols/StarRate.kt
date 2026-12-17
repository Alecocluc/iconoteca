package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.StarRate: ImageVector
    get() {
        if (_StarRate != null) {
            return _StarRate!!
        }
        _StarRate = ImageVector.Builder(
            name = "StarRate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(343f, 677f)
                lineTo(480f, 573f)
                lineTo(617f, 677f)
                lineTo(562f, 504f)
                lineTo(688f, 422f)
                lineTo(537f, 422f)
                lineTo(480f, 249f)
                lineTo(423f, 422f)
                lineTo(272f, 422f)
                lineTo(398f, 504f)
                lineTo(343f, 677f)
                close()
                moveTo(480f, 652f)
                lineTo(307f, 784f)
                quadTo(298f, 791f, 289f, 790f)
                quadTo(280f, 789f, 272f, 784f)
                quadTo(264f, 779f, 260.5f, 770.5f)
                quadTo(257f, 762f, 260f, 751f)
                lineTo(326f, 536f)
                lineTo(156f, 414f)
                quadTo(147f, 408f, 144.5f, 398.5f)
                quadTo(142f, 389f, 145f, 381f)
                quadTo(148f, 373f, 155f, 366.5f)
                quadTo(162f, 360f, 173f, 360f)
                lineTo(384f, 360f)
                lineTo(451f, 136f)
                quadTo(454f, 125f, 462.5f, 119.5f)
                quadTo(471f, 114f, 480f, 114f)
                quadTo(489f, 114f, 497.5f, 119.5f)
                quadTo(506f, 125f, 509f, 136f)
                lineTo(576f, 360f)
                lineTo(787f, 360f)
                quadTo(798f, 360f, 805f, 366.5f)
                quadTo(812f, 373f, 815f, 381f)
                quadTo(818f, 389f, 815.5f, 398.5f)
                quadTo(813f, 408f, 804f, 414f)
                lineTo(634f, 536f)
                lineTo(700f, 751f)
                quadTo(703f, 762f, 699.5f, 770.5f)
                quadTo(696f, 779f, 688f, 784f)
                quadTo(680f, 789f, 671f, 790f)
                quadTo(662f, 791f, 653f, 784f)
                lineTo(480f, 652f)
                close()
                moveTo(480f, 463f)
                close()
            }
        }.build()
        return _StarRate!!
    }

@Suppress("ObjectPropertyName")
private var _StarRate: ImageVector? = null
