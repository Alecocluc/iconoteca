package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PausePresentation: ImageVector
    get() {
        if (_PausePresentation != null) {
            return _PausePresentation!!
        }
        _PausePresentation = ImageVector.Builder(
            name = "PausePresentation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(423.5f, 630.5f)
                quadTo(432f, 622f, 432f, 609f)
                lineTo(432f, 351f)
                quadTo(432f, 338f, 423.5f, 329.5f)
                quadTo(415f, 321f, 402f, 321f)
                quadTo(389f, 321f, 380.5f, 329.5f)
                quadTo(372f, 338f, 372f, 351f)
                lineTo(372f, 609f)
                quadTo(372f, 622f, 380.5f, 630.5f)
                quadTo(389f, 639f, 402f, 639f)
                quadTo(415f, 639f, 423.5f, 630.5f)
                close()
                moveTo(579.5f, 630.5f)
                quadTo(588f, 622f, 588f, 609f)
                lineTo(588f, 351f)
                quadTo(588f, 338f, 579.5f, 329.5f)
                quadTo(571f, 321f, 558f, 321f)
                quadTo(545f, 321f, 536.5f, 329.5f)
                quadTo(528f, 338f, 528f, 351f)
                lineTo(528f, 609f)
                quadTo(528f, 622f, 536.5f, 630.5f)
                quadTo(545f, 639f, 558f, 639f)
                quadTo(571f, 639f, 579.5f, 630.5f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _PausePresentation!!
    }

@Suppress("ObjectPropertyName")
private var _PausePresentation: ImageVector? = null
