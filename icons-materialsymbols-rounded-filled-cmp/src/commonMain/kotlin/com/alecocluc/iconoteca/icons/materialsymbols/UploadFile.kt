package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.UploadFile: ImageVector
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
                quadTo(452f, 741f, 460.5f, 749.5f)
                quadTo(469f, 758f, 482f, 758f)
                quadTo(495f, 758f, 503.5f, 749.5f)
                quadTo(512f, 741f, 512f, 728f)
                lineTo(512f, 557f)
                lineTo(573f, 618f)
                quadTo(576f, 621f, 588f, 616f)
                quadTo(600f, 611f, 610.5f, 607f)
                quadTo(621f, 603f, 625f, 603.5f)
                quadTo(629f, 604f, 615f, 618f)
                quadTo(624f, 609f, 623.5f, 597f)
                quadTo(623f, 585f, 614f, 576f)
                lineTo(501f, 466f)
                quadTo(496f, 461f, 491f, 459f)
                quadTo(486f, 457f, 480f, 457f)
                quadTo(474f, 457f, 469f, 459f)
                quadTo(464f, 461f, 459f, 466f)
                lineTo(347f, 578f)
                quadTo(338f, 587f, 338f, 599f)
                quadTo(338f, 611f, 347f, 620f)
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
                quadTo(568f, 80f, 579.5f, 85f)
                quadTo(591f, 90f, 599f, 98f)
                lineTo(782f, 281f)
                quadTo(790f, 289f, 795f, 300.5f)
                quadTo(800f, 312f, 800f, 324f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 296f)
                quadTo(551f, 309f, 559.5f, 317.5f)
                quadTo(568f, 326f, 581f, 326f)
                lineTo(740f, 326f)
                lineTo(551f, 140f)
                lineTo(551f, 296f)
                close()
            }
        }.build()
        return _UploadFile!!
    }

@Suppress("ObjectPropertyName")
private var _UploadFile: ImageVector? = null
