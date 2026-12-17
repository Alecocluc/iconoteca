package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CloudAlert: ImageVector
    get() {
        if (_CloudAlert != null) {
            return _CloudAlert!!
        }
        _CloudAlert = ImageVector.Builder(
            name = "CloudAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251f, 800f)
                quadTo(163f, 800f, 101.5f, 738.5f)
                quadTo(40f, 677f, 40f, 589f)
                quadTo(40f, 511f, 90f, 452f)
                quadTo(140f, 393f, 217f, 381f)
                quadTo(237f, 284f, 311f, 222.5f)
                quadTo(385f, 161f, 482f, 161f)
                quadTo(594f, 161f, 671f, 242.5f)
                quadTo(748f, 324f, 748f, 438f)
                lineTo(748f, 462f)
                quadTo(820f, 460f, 870f, 508.5f)
                quadTo(920f, 557f, 920f, 631f)
                quadTo(920f, 700f, 870f, 750f)
                quadTo(820f, 800f, 751f, 800f)
                lineTo(251f, 800f)
                close()
                moveTo(501.5f, 621.5f)
                quadTo(510f, 613f, 510f, 600f)
                quadTo(510f, 587f, 501.5f, 578.5f)
                quadTo(493f, 570f, 480f, 570f)
                quadTo(467f, 570f, 458.5f, 578.5f)
                quadTo(450f, 587f, 450f, 600f)
                quadTo(450f, 613f, 458.5f, 621.5f)
                quadTo(467f, 630f, 480f, 630f)
                quadTo(493f, 630f, 501.5f, 621.5f)
                close()
                moveTo(501.5f, 491.5f)
                quadTo(510f, 483f, 510f, 470f)
                lineTo(510f, 350f)
                quadTo(510f, 337f, 501.5f, 328.5f)
                quadTo(493f, 320f, 480f, 320f)
                quadTo(467f, 320f, 458.5f, 328.5f)
                quadTo(450f, 337f, 450f, 350f)
                lineTo(450f, 470f)
                quadTo(450f, 483f, 458.5f, 491.5f)
                quadTo(467f, 500f, 480f, 500f)
                quadTo(493f, 500f, 501.5f, 491.5f)
                close()
            }
        }.build()
        return _CloudAlert!!
    }

@Suppress("ObjectPropertyName")
private var _CloudAlert: ImageVector? = null
