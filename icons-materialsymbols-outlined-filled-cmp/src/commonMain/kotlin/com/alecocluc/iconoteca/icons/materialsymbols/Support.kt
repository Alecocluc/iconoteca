package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Support: ImageVector
    get() {
        if (_Support != null) {
            return _Support!!
        }
        _Support = ImageVector.Builder(
            name = "Support",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(359f, 800f)
                lineTo(422f, 650f)
                quadTo(384f, 637f, 354.5f, 608.5f)
                quadTo(325f, 580f, 310f, 539f)
                lineTo(160f, 599f)
                quadTo(191f, 670f, 242f, 722f)
                quadTo(293f, 774f, 359f, 800f)
                close()
                moveTo(309f, 422f)
                quadTo(325f, 381f, 354f, 352f)
                quadTo(383f, 323f, 421f, 310f)
                lineTo(361f, 160f)
                quadTo(286f, 191f, 234f, 243.5f)
                quadTo(182f, 296f, 160f, 362f)
                lineTo(309f, 422f)
                close()
                moveTo(565f, 565f)
                quadTo(600f, 530f, 600f, 480f)
                quadTo(600f, 430f, 565f, 395f)
                quadTo(530f, 360f, 480f, 360f)
                quadTo(430f, 360f, 395f, 395f)
                quadTo(360f, 430f, 360f, 480f)
                quadTo(360f, 530f, 395f, 565f)
                quadTo(430f, 600f, 480f, 600f)
                quadTo(530f, 600f, 565f, 565f)
                close()
                moveTo(601f, 800f)
                quadTo(670f, 772f, 721f, 720.5f)
                quadTo(772f, 669f, 800f, 601f)
                lineTo(650f, 539f)
                quadTo(635f, 581f, 605.5f, 609.5f)
                quadTo(576f, 638f, 538f, 650f)
                lineTo(601f, 800f)
                close()
                moveTo(650f, 421f)
                lineTo(800f, 359f)
                quadTo(772f, 291f, 720.5f, 239.5f)
                quadTo(669f, 188f, 601f, 160f)
                lineTo(540f, 310f)
                quadTo(578f, 323f, 606f, 351.5f)
                quadTo(634f, 380f, 650f, 421f)
                close()
            }
        }.build()
        return _Support!!
    }

@Suppress("ObjectPropertyName")
private var _Support: ImageVector? = null
