package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Compress: ImageVector
    get() {
        if (_Compress != null) {
            return _Compress!!
        }
        _Compress = ImageVector.Builder(
            name = "Compress",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 550f)
                lineTo(160f, 480f)
                lineTo(800f, 480f)
                lineTo(800f, 550f)
                lineTo(160f, 550f)
                close()
                moveTo(160f, 429f)
                lineTo(160f, 369f)
                lineTo(800f, 369f)
                lineTo(800f, 429f)
                lineTo(160f, 429f)
                close()
                moveTo(449f, 880f)
                lineTo(449f, 722f)
                lineTo(372f, 798f)
                lineTo(330f, 756f)
                lineTo(479f, 608f)
                lineTo(626f, 756f)
                lineTo(584f, 798f)
                lineTo(509f, 722f)
                lineTo(509f, 880f)
                lineTo(449f, 880f)
                close()
                moveTo(479f, 312f)
                lineTo(331f, 164f)
                lineTo(373f, 122f)
                lineTo(448f, 198f)
                lineTo(448f, 40f)
                lineTo(508f, 40f)
                lineTo(508f, 198f)
                lineTo(585f, 122f)
                lineTo(627f, 164f)
                lineTo(479f, 312f)
                close()
            }
        }.build()
        return _Compress!!
    }

@Suppress("ObjectPropertyName")
private var _Compress: ImageVector? = null
