package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PausePresentation: ImageVector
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
                moveTo(423.5f, 630.37f)
                quadTo(432f, 621.75f, 432f, 609f)
                lineTo(432f, 351f)
                quadTo(432f, 338.25f, 423.32f, 329.62f)
                quadTo(414.65f, 321f, 401.82f, 321f)
                quadTo(389f, 321f, 380.5f, 329.62f)
                quadTo(372f, 338.25f, 372f, 351f)
                lineTo(372f, 609f)
                quadTo(372f, 621.75f, 380.68f, 630.37f)
                quadTo(389.35f, 639f, 402.18f, 639f)
                quadTo(415f, 639f, 423.5f, 630.37f)
                close()
                moveTo(579.5f, 630.37f)
                quadTo(588f, 621.75f, 588f, 609f)
                lineTo(588f, 351f)
                quadTo(588f, 338.25f, 579.32f, 329.62f)
                quadTo(570.65f, 321f, 557.82f, 321f)
                quadTo(545f, 321f, 536.5f, 329.62f)
                quadTo(528f, 338.25f, 528f, 351f)
                lineTo(528f, 609f)
                quadTo(528f, 621.75f, 536.68f, 630.37f)
                quadTo(545.35f, 639f, 558.18f, 639f)
                quadTo(571f, 639f, 579.5f, 630.37f)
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
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _PausePresentation!!
    }

@Suppress("ObjectPropertyName")
private var _PausePresentation: ImageVector? = null
