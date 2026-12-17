package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NoPhotography: ImageVector
    get() {
        if (_NoPhotography != null) {
            return _NoPhotography!!
        }
        _NoPhotography = ImageVector.Builder(
            name = "NoPhotography",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(754f, 840f)
                lineTo(140f, 840f)
                quadTo(115f, 840f, 97.5f, 822.5f)
                quadTo(80f, 805f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 242f, 97.5f, 224.5f)
                quadTo(115f, 207f, 140f, 207f)
                lineTo(207f, 207f)
                lineTo(207f, 293f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(880f, 794f)
                lineTo(646f, 560f)
                quadTo(654f, 517f, 643f, 475.5f)
                quadTo(632f, 434f, 601f, 403f)
                quadTo(570f, 372f, 528.5f, 361.5f)
                quadTo(487f, 351f, 444f, 358f)
                lineTo(290f, 204f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(673f, 207f)
                lineTo(820f, 207f)
                quadTo(845f, 207f, 862.5f, 224.5f)
                quadTo(880f, 242f, 880f, 267f)
                lineTo(880f, 794f)
                close()
                moveTo(480f, 694f)
                quadTo(506f, 694f, 531f, 686.5f)
                quadTo(556f, 679f, 578f, 664f)
                lineTo(340f, 426f)
                quadTo(325f, 448f, 317.5f, 473f)
                quadTo(310f, 498f, 310f, 524f)
                quadTo(310f, 595f, 359.5f, 644.5f)
                quadTo(409f, 694f, 480f, 694f)
                close()
                moveTo(480f, 634f)
                quadTo(434f, 634f, 402f, 602f)
                quadTo(370f, 570f, 370f, 524f)
                quadTo(370f, 502f, 378f, 482f)
                quadTo(386f, 462f, 402f, 446f)
                lineTo(558f, 602f)
                quadTo(542f, 618f, 522f, 626f)
                quadTo(502f, 634f, 480f, 634f)
                close()
            }
        }.build()
        return _NoPhotography!!
    }

@Suppress("ObjectPropertyName")
private var _NoPhotography: ImageVector? = null
