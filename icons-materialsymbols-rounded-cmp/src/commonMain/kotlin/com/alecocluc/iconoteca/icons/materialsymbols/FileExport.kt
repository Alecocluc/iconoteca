package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FileExport: ImageVector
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
                moveTo(329f, 753f)
                lineTo(222f, 860f)
                quadTo(213f, 869f, 201f, 868.5f)
                quadTo(189f, 868f, 179.61f, 859f)
                quadTo(171f, 850f, 171f, 838f)
                quadTo(171f, 826f, 180f, 817f)
                lineTo(287f, 710f)
                lineTo(191f, 710f)
                quadTo(178.25f, 710f, 169.63f, 701.32f)
                quadTo(161f, 692.65f, 161f, 679.82f)
                quadTo(161f, 667f, 169.63f, 658.5f)
                quadTo(178.25f, 650f, 191f, 650f)
                lineTo(359f, 650f)
                quadTo(371.75f, 650f, 380.38f, 658.62f)
                quadTo(389f, 667.25f, 389f, 680f)
                lineTo(389f, 848f)
                quadTo(389f, 860.75f, 380.32f, 869.37f)
                quadTo(371.65f, 878f, 358.82f, 878f)
                quadTo(346f, 878f, 337.5f, 869.37f)
                quadTo(329f, 860.75f, 329f, 848f)
                lineTo(329f, 753f)
                close()
                moveTo(168.5f, 581.37f)
                quadTo(160f, 572.75f, 160f, 560f)
                lineTo(160f, 140f)
                quadTo(160f, 115.25f, 177.63f, 97.62f)
                quadTo(195.25f, 80f, 220f, 80f)
                lineTo(560f, 80f)
                lineTo(800f, 320f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(479f, 880f)
                quadTo(466.25f, 880f, 457.63f, 871.32f)
                quadTo(449f, 862.65f, 449f, 849.82f)
                quadTo(449f, 837f, 457.63f, 828.5f)
                quadTo(466.25f, 820f, 479f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 360f)
                lineTo(550f, 360f)
                quadTo(537.25f, 360f, 528.63f, 351.37f)
                quadTo(520f, 342.75f, 520f, 330f)
                lineTo(520f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 560f)
                quadTo(220f, 572.75f, 211.32f, 581.37f)
                quadTo(202.65f, 590f, 189.82f, 590f)
                quadTo(177f, 590f, 168.5f, 581.37f)
                close()
            }
        }.build()
        return _FileExport!!
    }

@Suppress("ObjectPropertyName")
private var _FileExport: ImageVector? = null
