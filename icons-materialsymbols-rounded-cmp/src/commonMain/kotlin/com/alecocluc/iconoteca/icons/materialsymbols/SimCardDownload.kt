package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SimCardDownload: ImageVector
    get() {
        if (_SimCardDownload != null) {
            return _SimCardDownload!!
        }
        _SimCardDownload = ImageVector.Builder(
            name = "SimCardDownload",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 566f)
                lineTo(512f, 402f)
                quadTo(512f, 389.25f, 503.32f, 380.62f)
                quadTo(494.65f, 372f, 481.82f, 372f)
                quadTo(469f, 372f, 460.5f, 380.62f)
                quadTo(452f, 389.25f, 452f, 402f)
                lineTo(452f, 566f)
                lineTo(390f, 504f)
                quadTo(381f, 495f, 368.9f, 495f)
                quadTo(356.8f, 495f, 348f, 504f)
                quadTo(339f, 513f, 339f, 525.5f)
                quadTo(339f, 538f, 348f, 547f)
                lineTo(461f, 661f)
                quadTo(470f, 670f, 482f, 670f)
                quadTo(494f, 670f, 503f, 661f)
                lineTo(617f, 547f)
                quadTo(626f, 538f, 626f, 525.5f)
                quadTo(626f, 513f, 617f, 504f)
                quadTo(608f, 495f, 595.5f, 495f)
                quadTo(583f, 495f, 574f, 504f)
                lineTo(512f, 566f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 344f)
                quadTo(160f, 331.56f, 165f, 320.28f)
                quadTo(170f, 309f, 178f, 301f)
                lineTo(381f, 98f)
                quadTo(389f, 90f, 400.28f, 85f)
                quadTo(411.56f, 80f, 424f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(426f, 140f)
                lineTo(220f, 346.12f)
                lineTo(220f, 820f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _SimCardDownload!!
    }

@Suppress("ObjectPropertyName")
private var _SimCardDownload: ImageVector? = null
