package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ScanDelete: ImageVector
    get() {
        if (_ScanDelete != null) {
            return _ScanDelete!!
        }
        _ScanDelete = ImageVector.Builder(
            name = "ScanDelete",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(551f, 326f)
                lineTo(740f, 326f)
                lineTo(551f, 140f)
                lineTo(551f, 326f)
                close()
                moveTo(636f, 846f)
                lineTo(594f, 804f)
                lineTo(678f, 720f)
                lineTo(594f, 636f)
                lineTo(636f, 594f)
                lineTo(720f, 678f)
                lineTo(804f, 594f)
                lineTo(846f, 636f)
                lineTo(763f, 720f)
                lineTo(846f, 804f)
                lineTo(804f, 846f)
                lineTo(720f, 763f)
                lineTo(636f, 846f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 526f)
                quadTo(780f, 518f, 760f, 514f)
                quadTo(740f, 510f, 719f, 510f)
                quadTo(632f, 510f, 571f, 571f)
                quadTo(510f, 632f, 510f, 719f)
                quadTo(510f, 766f, 530f, 808f)
                quadTo(550f, 850f, 585f, 880f)
                lineTo(220f, 880f)
                close()
            }
        }.build()
        return _ScanDelete!!
    }

@Suppress("ObjectPropertyName")
private var _ScanDelete: ImageVector? = null
