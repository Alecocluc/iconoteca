package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.IosShare: ImageVector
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
                lineTo(389f, 291f)
                lineTo(389f, 351f)
                lineTo(220f, 351f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 351f)
                lineTo(569f, 351f)
                lineTo(569f, 291f)
                lineTo(740f, 291f)
                quadTo(764f, 291f, 782f, 309f)
                quadTo(800f, 327f, 800f, 351f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(449f, 613f)
                lineTo(449f, 156f)
                lineTo(361f, 244f)
                lineTo(318f, 201f)
                lineTo(479f, 40f)
                lineTo(640f, 201f)
                lineTo(597f, 244f)
                lineTo(509f, 156f)
                lineTo(509f, 613f)
                lineTo(449f, 613f)
                close()
            }
        }.build()
        return _IosShare!!
    }

@Suppress("ObjectPropertyName")
private var _IosShare: ImageVector? = null
