package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FilePresent: ImageVector
    get() {
        if (_FilePresent != null) {
            return _FilePresent!!
        }
        _FilePresent = ImageVector.Builder(
            name = "FilePresent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 740f)
                quadTo(539f, 740f, 579.5f, 699f)
                quadTo(620f, 658f, 620f, 600f)
                lineTo(620f, 480f)
                quadTo(620f, 472f, 614f, 466f)
                quadTo(608f, 460f, 600f, 460f)
                quadTo(592f, 460f, 586f, 466f)
                quadTo(580f, 472f, 580f, 480f)
                lineTo(580f, 600f)
                quadTo(580f, 642f, 551f, 671f)
                quadTo(522f, 700f, 480f, 700f)
                quadTo(438f, 700f, 409f, 671f)
                quadTo(380f, 642f, 380f, 600f)
                lineTo(380f, 380f)
                quadTo(380f, 362f, 391.5f, 351f)
                quadTo(403f, 340f, 420f, 340f)
                quadTo(438f, 340f, 449f, 351f)
                quadTo(460f, 362f, 460f, 380f)
                lineTo(460f, 560f)
                quadTo(460f, 568f, 466f, 574f)
                quadTo(472f, 580f, 480f, 580f)
                quadTo(488f, 580f, 494f, 574f)
                quadTo(500f, 568f, 500f, 560f)
                lineTo(500f, 380f)
                quadTo(500f, 346f, 477f, 323f)
                quadTo(454f, 300f, 420f, 300f)
                quadTo(387f, 300f, 363.5f, 323f)
                quadTo(340f, 346f, 340f, 380f)
                lineTo(340f, 600f)
                quadTo(340f, 658f, 381f, 699f)
                quadTo(422f, 740f, 480f, 740f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(554f, 140f)
                lineTo(554f, 296f)
                quadTo(554f, 309f, 562.5f, 317.5f)
                quadTo(571f, 326f, 584f, 326f)
                lineTo(740f, 326f)
                lineTo(554f, 140f)
                close()
            }
        }.build()
        return _FilePresent!!
    }

@Suppress("ObjectPropertyName")
private var _FilePresent: ImageVector? = null
