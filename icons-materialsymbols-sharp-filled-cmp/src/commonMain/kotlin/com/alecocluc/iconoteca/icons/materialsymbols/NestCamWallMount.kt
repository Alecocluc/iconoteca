package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NestCamWallMount: ImageVector
    get() {
        if (_NestCamWallMount != null) {
            return _NestCamWallMount!!
        }
        _NestCamWallMount = ImageVector.Builder(
            name = "NestCamWallMount",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(102f, 675f)
                quadTo(80f, 653f, 80f, 622f)
                lineTo(80f, 317f)
                quadTo(80f, 286f, 102f, 264f)
                quadTo(124f, 242f, 155f, 242f)
                quadTo(186f, 242f, 208f, 263.5f)
                quadTo(230f, 285f, 230f, 316f)
                quadTo(263f, 254f, 324f, 216f)
                quadTo(385f, 178f, 460f, 178f)
                quadTo(512f, 178f, 559.5f, 197.5f)
                quadTo(607f, 217f, 644f, 254f)
                lineTo(873f, 483f)
                lineTo(506f, 850f)
                lineTo(276f, 622f)
                quadTo(262f, 608f, 250.5f, 592.5f)
                quadTo(239f, 577f, 230f, 560f)
                lineTo(230f, 622f)
                quadTo(230f, 653f, 208f, 675f)
                quadTo(186f, 697f, 155f, 697f)
                quadTo(124f, 697f, 102f, 675f)
                close()
            }
        }.build()
        return _NestCamWallMount!!
    }

@Suppress("ObjectPropertyName")
private var _NestCamWallMount: ImageVector? = null
