package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CreditScore: ImageVector
    get() {
        if (_CreditScore != null) {
            return _CreditScore!!
        }
        _CreditScore = ImageVector.Builder(
            name = "CreditScore",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 435f)
                quadTo(880f, 445f, 873f, 452f)
                quadTo(866f, 459f, 856f, 459f)
                quadTo(826f, 459f, 810f, 486.5f)
                quadTo(794f, 514f, 774f, 534f)
                lineTo(598f, 709f)
                lineTo(535f, 646f)
                quadTo(509f, 620f, 471f, 620f)
                quadTo(433f, 620f, 407f, 646f)
                quadTo(373f, 680f, 379.5f, 712.5f)
                quadTo(386f, 745f, 409f, 774f)
                quadTo(416f, 782f, 412f, 791f)
                quadTo(408f, 800f, 398f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 320f)
                lineTo(140f, 459f)
                lineTo(820f, 459f)
                lineTo(820f, 320f)
                lineTo(140f, 320f)
                close()
                moveTo(598f, 794f)
                lineTo(816f, 576f)
                quadTo(825f, 567f, 837.5f, 567.5f)
                quadTo(850f, 568f, 859f, 577f)
                quadTo(867f, 586f, 867.5f, 598f)
                quadTo(868f, 610f, 859f, 619f)
                lineTo(619f, 859f)
                quadTo(614f, 864f, 609f, 866f)
                quadTo(604f, 868f, 598f, 868f)
                quadTo(593f, 868f, 587.5f, 866f)
                quadTo(582f, 864f, 577f, 859f)
                lineTo(449f, 731f)
                quadTo(440f, 722f, 440.5f, 709.5f)
                quadTo(441f, 697f, 450f, 688f)
                quadTo(459f, 679f, 471.5f, 679f)
                quadTo(484f, 679f, 493f, 688f)
                lineTo(598f, 794f)
                close()
            }
        }.build()
        return _CreditScore!!
    }

@Suppress("ObjectPropertyName")
private var _CreditScore: ImageVector? = null
