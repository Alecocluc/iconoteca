package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.UploadFile: ImageVector
    get() {
        if (_UploadFile != null) {
            return _UploadFile!!
        }
        _UploadFile = ImageVector.Builder(
            name = "UploadFile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(452f, 557f)
                lineTo(452f, 728f)
                quadTo(452f, 740.75f, 460.68f, 749.37f)
                quadTo(469.35f, 758f, 482.18f, 758f)
                quadTo(495f, 758f, 503.5f, 749.37f)
                quadTo(512f, 740.75f, 512f, 728f)
                lineTo(512f, 557f)
                lineTo(573f, 618f)
                quadTo(576f, 621f, 588f, 616f)
                quadTo(600f, 611f, 610.5f, 607f)
                quadTo(621f, 603f, 625f, 603.5f)
                quadTo(629f, 604f, 615f, 618f)
                quadTo(624f, 609f, 623.5f, 597f)
                quadTo(623f, 585f, 614f, 576f)
                lineTo(501f, 466f)
                quadTo(496f, 461f, 490.87f, 459f)
                quadTo(485.73f, 457f, 479.87f, 457f)
                quadTo(474f, 457f, 469f, 459f)
                quadTo(464f, 461f, 459f, 466f)
                lineTo(347f, 578f)
                quadTo(338f, 587f, 338f, 599f)
                quadTo(338f, 611f, 347f, 620.39f)
                quadTo(356f, 629f, 368f, 629f)
                quadTo(380f, 629f, 389f, 620f)
                lineTo(452f, 557f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(556f, 80f)
                quadTo(568.44f, 80f, 579.72f, 85f)
                quadTo(591f, 90f, 599f, 98f)
                lineTo(782f, 281f)
                quadTo(790f, 289f, 795f, 300.28f)
                quadTo(800f, 311.56f, 800f, 324f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 296f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(581f, 326f)
                quadTo(568.25f, 326f, 559.63f, 317.37f)
                quadTo(551f, 308.75f, 551f, 296f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 326f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _UploadFile!!
    }

@Suppress("ObjectPropertyName")
private var _UploadFile: ImageVector? = null
