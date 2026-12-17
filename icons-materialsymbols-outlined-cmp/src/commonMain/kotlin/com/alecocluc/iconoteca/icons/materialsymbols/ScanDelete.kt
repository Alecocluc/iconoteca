package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ScanDelete: ImageVector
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
                moveTo(220f, 140f)
                lineTo(220f, 326f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 808.5f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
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
                quadTo(786f, 520f, 771f, 516.5f)
                quadTo(756f, 513f, 740f, 511f)
                lineTo(740f, 326f)
                lineTo(551f, 326f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(536f, 820f)
                quadTo(546f, 837f, 558f, 852f)
                quadTo(570f, 867f, 585f, 880f)
                lineTo(220f, 880f)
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
            }
        }.build()
        return _ScanDelete!!
    }

@Suppress("ObjectPropertyName")
private var _ScanDelete: ImageVector? = null
