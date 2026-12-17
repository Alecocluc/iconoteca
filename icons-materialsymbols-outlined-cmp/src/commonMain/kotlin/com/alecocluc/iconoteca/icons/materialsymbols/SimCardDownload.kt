package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SimCardDownload: ImageVector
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
                moveTo(482f, 682f)
                lineTo(638f, 526f)
                lineTo(595f, 483f)
                lineTo(512f, 566f)
                lineTo(512f, 372f)
                lineTo(452f, 372f)
                lineTo(452f, 566f)
                lineTo(369f, 483f)
                lineTo(326f, 526f)
                lineTo(482f, 682f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 319f)
                lineTo(399f, 80f)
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
