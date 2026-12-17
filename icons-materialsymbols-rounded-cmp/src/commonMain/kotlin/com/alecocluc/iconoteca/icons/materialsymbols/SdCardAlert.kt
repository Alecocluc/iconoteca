package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SdCardAlert: ImageVector
    get() {
        if (_SdCardAlert != null) {
            return _SdCardAlert!!
        }
        _SdCardAlert = ImageVector.Builder(
            name = "SdCardAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(480f, 671f)
                quadTo(494f, 671f, 504.5f, 660.5f)
                quadTo(515f, 650f, 515f, 636f)
                quadTo(515f, 622f, 504.5f, 611.5f)
                quadTo(494f, 601f, 480f, 601f)
                quadTo(466f, 601f, 455.5f, 611.5f)
                quadTo(445f, 622f, 445f, 636f)
                quadTo(445f, 650f, 455.5f, 660.5f)
                quadTo(466f, 671f, 480f, 671f)
                close()
                moveTo(503.5f, 519.37f)
                quadTo(512f, 510.75f, 512f, 498f)
                lineTo(512f, 353f)
                quadTo(512f, 340.25f, 503.32f, 331.62f)
                quadTo(494.65f, 323f, 481.82f, 323f)
                quadTo(469f, 323f, 460.5f, 331.62f)
                quadTo(452f, 340.25f, 452f, 353f)
                lineTo(452f, 498f)
                quadTo(452f, 510.75f, 460.68f, 519.37f)
                quadTo(469.35f, 528f, 482.18f, 528f)
                quadTo(495f, 528f, 503.5f, 519.37f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _SdCardAlert!!
    }

@Suppress("ObjectPropertyName")
private var _SdCardAlert: ImageVector? = null
