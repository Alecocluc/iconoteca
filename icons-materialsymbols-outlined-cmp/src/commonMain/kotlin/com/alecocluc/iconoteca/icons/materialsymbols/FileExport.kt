package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FileExport: ImageVector
    get() {
        if (_FileExport != null) {
            return _FileExport!!
        }
        _FileExport = ImageVector.Builder(
            name = "FileExport",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(201f, 881f)
                lineTo(159f, 838f)
                lineTo(287f, 710f)
                lineTo(161f, 710f)
                lineTo(161f, 650f)
                lineTo(389f, 650f)
                lineTo(389f, 878f)
                lineTo(329f, 878f)
                lineTo(329f, 753f)
                lineTo(201f, 881f)
                close()
                moveTo(449f, 880f)
                lineTo(449f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 360f)
                lineTo(520f, 360f)
                lineTo(520f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 590f)
                lineTo(160f, 590f)
                lineTo(160f, 140f)
                quadTo(160f, 115.25f, 177.63f, 97.62f)
                quadTo(195.25f, 80f, 220f, 80f)
                lineTo(560f, 80f)
                lineTo(800f, 320f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(449f, 880f)
                close()
            }
        }.build()
        return _FileExport!!
    }

@Suppress("ObjectPropertyName")
private var _FileExport: ImageVector? = null
