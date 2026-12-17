package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BodySystem: ImageVector
    get() {
        if (_BodySystem != null) {
            return _BodySystem!!
        }
        _BodySystem = ImageVector.Builder(
            name = "BodySystem",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 720f)
                lineTo(404f, 334f)
                lineTo(303f, 377f)
                lineTo(303f, 470f)
                lineTo(242f, 470f)
                lineTo(242f, 337f)
                lineTo(434f, 256f)
                quadTo(448f, 250f, 463.5f, 248.5f)
                quadTo(479f, 247f, 494f, 250f)
                quadTo(511f, 253f, 523.5f, 261f)
                quadTo(536f, 269f, 544f, 281f)
                lineTo(586f, 347f)
                quadTo(612f, 388f, 653.5f, 419f)
                quadTo(695f, 450f, 723f, 450f)
                lineTo(723f, 510f)
                quadTo(683f, 508f, 629f, 476.5f)
                quadTo(575f, 445f, 532f, 386f)
                lineTo(505f, 484f)
                lineTo(597f, 567f)
                lineTo(597f, 720f)
                lineTo(537f, 720f)
                lineTo(537f, 598f)
                lineTo(437f, 507f)
                lineTo(385f, 720f)
                lineTo(324f, 720f)
                close()
                moveTo(498.5f, 184.5f)
                quadTo(477f, 163f, 477f, 133f)
                quadTo(477f, 103f, 498.5f, 81.5f)
                quadTo(520f, 60f, 550f, 60f)
                quadTo(580f, 60f, 601.5f, 81.5f)
                quadTo(623f, 103f, 623f, 133f)
                quadTo(623f, 163f, 601.5f, 184.5f)
                quadTo(580f, 206f, 550f, 206f)
                quadTo(520f, 206f, 498.5f, 184.5f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 362f, 141.5f, 267f)
                quadTo(203f, 172f, 302f, 122f)
                lineTo(329f, 176f)
                quadTo(244f, 218f, 192f, 299f)
                quadTo(140f, 380f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                lineTo(880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _BodySystem!!
    }

@Suppress("ObjectPropertyName")
private var _BodySystem: ImageVector? = null
