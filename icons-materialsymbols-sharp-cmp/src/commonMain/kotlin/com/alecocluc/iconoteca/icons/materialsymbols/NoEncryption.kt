package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.NoEncryption: ImageVector
    get() {
        if (_NoEncryption != null) {
            return _NoEncryption!!
        }
        _NoEncryption = ImageVector.Builder(
            name = "NoEncryption",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800f, 713f)
                lineTo(740f, 653f)
                lineTo(740f, 386f)
                lineTo(473f, 386f)
                lineTo(413f, 326f)
                lineTo(610f, 326f)
                lineTo(610f, 231f)
                quadTo(610f, 176f, 570.5f, 138f)
                quadTo(531f, 100f, 476f, 100f)
                quadTo(420f, 100f, 381.5f, 138.5f)
                quadTo(343f, 177f, 343f, 231f)
                lineTo(343f, 256f)
                lineTo(288f, 201f)
                quadTo(297f, 131f, 350.5f, 85.5f)
                quadTo(404f, 40f, 476f, 40f)
                quadTo(557f, 40f, 613.5f, 95.5f)
                quadTo(670f, 151f, 670f, 231f)
                lineTo(670f, 326f)
                lineTo(800f, 326f)
                lineTo(800f, 713f)
                close()
                moveTo(867f, 978f)
                lineTo(769f, 880f)
                lineTo(160f, 880f)
                lineTo(160f, 326f)
                lineTo(215f, 326f)
                lineTo(-14f, 97f)
                lineTo(29f, 55f)
                lineTo(910f, 936f)
                lineTo(867f, 978f)
                close()
                moveTo(710f, 820f)
                lineTo(535f, 646f)
                quadTo(524f, 657f, 511f, 662f)
                quadTo(498f, 667f, 482f, 667f)
                quadTo(450f, 667f, 428.5f, 646f)
                quadTo(407f, 625f, 407f, 593f)
                quadTo(407f, 577f, 412.5f, 563.5f)
                quadTo(418f, 550f, 429f, 539f)
                lineTo(275f, 386f)
                lineTo(220f, 386f)
                lineTo(220f, 820f)
                lineTo(710f, 820f)
                close()
                moveTo(493f, 603f)
                close()
                moveTo(606f, 519f)
                close()
            }
        }.build()
        return _NoEncryption!!
    }

@Suppress("ObjectPropertyName")
private var _NoEncryption: ImageVector? = null
