package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.IosShare: ImageVector
    get() {
        if (_IosShare != null) {
            return _IosShare!!
        }
        _IosShare = ImageVector.Builder(
            name = "IosShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 351f)
                quadTo(160f, 327f, 178f, 309f)
                quadTo(196f, 291f, 220f, 291f)
                lineTo(359f, 291f)
                quadTo(371.75f, 291f, 380.38f, 299.68f)
                quadTo(389f, 308.35f, 389f, 321.18f)
                quadTo(389f, 334f, 380.38f, 342.5f)
                quadTo(371.75f, 351f, 359f, 351f)
                lineTo(220f, 351f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 351f)
                lineTo(599f, 351f)
                quadTo(586.25f, 351f, 577.63f, 342.32f)
                quadTo(569f, 333.65f, 569f, 320.82f)
                quadTo(569f, 308f, 577.63f, 299.5f)
                quadTo(586.25f, 291f, 599f, 291f)
                lineTo(740f, 291f)
                quadTo(764f, 291f, 782f, 309f)
                quadTo(800f, 327f, 800f, 351f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(457.5f, 604.37f)
                quadTo(449f, 595.75f, 449f, 583f)
                lineTo(449f, 156f)
                lineTo(382f, 223f)
                quadTo(373f, 232f, 361f, 232f)
                quadTo(349f, 232f, 339.61f, 223f)
                quadTo(331f, 214f, 331f, 201.5f)
                quadTo(331f, 189f, 340f, 180f)
                lineTo(458f, 61f)
                quadTo(463f, 56f, 468.13f, 54f)
                quadTo(473.27f, 52f, 479.13f, 52f)
                quadTo(485f, 52f, 490f, 54f)
                quadTo(495f, 56f, 500f, 61f)
                lineTo(619f, 180f)
                quadTo(628f, 189f, 628f, 201.16f)
                quadTo(628f, 213.32f, 619.39f, 222.16f)
                quadTo(610f, 231f, 597.53f, 231f)
                quadTo(585.07f, 231f, 576f, 222f)
                lineTo(509f, 156f)
                lineTo(509f, 583f)
                quadTo(509f, 595.75f, 500.32f, 604.37f)
                quadTo(491.65f, 613f, 478.82f, 613f)
                quadTo(466f, 613f, 457.5f, 604.37f)
                close()
            }
        }.build()
        return _IosShare!!
    }

@Suppress("ObjectPropertyName")
private var _IosShare: ImageVector? = null
