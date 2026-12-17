package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Expand: ImageVector
    get() {
        if (_Expand != null) {
            return _Expand!!
        }
        _Expand = ImageVector.Builder(
            name = "Expand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 880f)
                quadTo(177f, 880f, 168.5f, 871.5f)
                quadTo(160f, 863f, 160f, 850f)
                quadTo(160f, 837f, 168.5f, 828.5f)
                quadTo(177f, 820f, 190f, 820f)
                lineTo(770f, 820f)
                quadTo(783f, 820f, 791.5f, 828.5f)
                quadTo(800f, 837f, 800f, 850f)
                quadTo(800f, 863f, 791.5f, 871.5f)
                quadTo(783f, 880f, 770f, 880f)
                lineTo(190f, 880f)
                close()
                moveTo(471f, 766f)
                quadTo(466f, 764f, 461f, 759f)
                lineTo(351f, 649f)
                quadTo(342f, 640f, 342.5f, 627.5f)
                quadTo(343f, 615f, 352f, 606f)
                quadTo(361f, 597f, 373.5f, 597f)
                quadTo(386f, 597f, 395f, 606f)
                lineTo(452f, 664f)
                lineTo(452f, 296f)
                lineTo(394f, 354f)
                quadTo(385f, 363f, 373f, 363f)
                quadTo(361f, 363f, 352f, 354f)
                quadTo(343f, 345f, 343f, 332.5f)
                quadTo(343f, 320f, 352f, 311f)
                lineTo(461f, 201f)
                quadTo(466f, 196f, 471f, 194f)
                quadTo(476f, 192f, 482f, 192f)
                quadTo(488f, 192f, 493f, 194f)
                quadTo(498f, 196f, 503f, 201f)
                lineTo(613f, 311f)
                quadTo(622f, 320f, 622f, 332f)
                quadTo(622f, 344f, 613f, 353f)
                quadTo(604f, 362f, 591.5f, 362f)
                quadTo(579f, 362f, 570f, 353f)
                lineTo(512f, 296f)
                lineTo(512f, 664f)
                lineTo(570f, 606f)
                quadTo(579f, 597f, 591.5f, 597.5f)
                quadTo(604f, 598f, 613f, 607f)
                quadTo(622f, 616f, 622f, 628.5f)
                quadTo(622f, 641f, 613f, 650f)
                lineTo(503f, 759f)
                quadTo(498f, 764f, 493f, 766f)
                quadTo(488f, 768f, 482f, 768f)
                quadTo(476f, 768f, 471f, 766f)
                close()
                moveTo(190f, 140f)
                quadTo(177f, 140f, 168.5f, 131.5f)
                quadTo(160f, 123f, 160f, 110f)
                quadTo(160f, 97f, 168.5f, 88.5f)
                quadTo(177f, 80f, 190f, 80f)
                lineTo(770f, 80f)
                quadTo(783f, 80f, 791.5f, 88.5f)
                quadTo(800f, 97f, 800f, 110f)
                quadTo(800f, 123f, 791.5f, 131.5f)
                quadTo(783f, 140f, 770f, 140f)
                lineTo(190f, 140f)
                close()
            }
        }.build()
        return _Expand!!
    }

@Suppress("ObjectPropertyName")
private var _Expand: ImageVector? = null
