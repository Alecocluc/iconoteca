package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BCircle: ImageVector
    get() {
        if (_BCircle != null) {
            return _BCircle!!
        }
        _BCircle = ImageVector.Builder(
            name = "BCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 701f)
                lineTo(497f, 701f)
                quadTo(569f, 701f, 607.5f, 668f)
                quadTo(646f, 635f, 646f, 575f)
                quadTo(646f, 530f, 622f, 503.5f)
                quadTo(598f, 477f, 550f, 469f)
                lineTo(550f, 467f)
                quadTo(589f, 459f, 610.5f, 433.5f)
                quadTo(632f, 408f, 632f, 368f)
                quadTo(632f, 311f, 593.5f, 285f)
                quadTo(555f, 259f, 471f, 259f)
                lineTo(380f, 259f)
                quadTo(367f, 259f, 358.5f, 267.5f)
                quadTo(350f, 276f, 350f, 289f)
                lineTo(350f, 671f)
                quadTo(350f, 684f, 358.5f, 692.5f)
                quadTo(367f, 701f, 380f, 701f)
                close()
                moveTo(400f, 450f)
                lineTo(400f, 299f)
                lineTo(473f, 299f)
                quadTo(530f, 299f, 555.5f, 316.5f)
                quadTo(581f, 334f, 581f, 373f)
                quadTo(581f, 415f, 558f, 432.5f)
                quadTo(535f, 450f, 482f, 450f)
                lineTo(400f, 450f)
                close()
                moveTo(400f, 661f)
                lineTo(400f, 490f)
                lineTo(484f, 490f)
                quadTo(541f, 490f, 567f, 509.5f)
                quadTo(593f, 529f, 593f, 572f)
                quadTo(593f, 617f, 567.5f, 639f)
                quadTo(542f, 661f, 488f, 661f)
                lineTo(400f, 661f)
                close()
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
                moveTo(721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 339f, 720.5f, 239.5f)
                quadTo(621f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _BCircle!!
    }

@Suppress("ObjectPropertyName")
private var _BCircle: ImageVector? = null
