package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Looks: ImageVector
    get() {
        if (_Looks != null) {
            return _Looks!!
        }
        _Looks = ImageVector.Builder(
            name = "Looks",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 680f)
                quadTo(40f, 589f, 74.5f, 509f)
                quadTo(109f, 429f, 169f, 369f)
                quadTo(229f, 309f, 309f, 274.5f)
                quadTo(389f, 240f, 480f, 240f)
                quadTo(571f, 240f, 651f, 274.5f)
                quadTo(731f, 309f, 791f, 369f)
                quadTo(851f, 429f, 885.5f, 509f)
                quadTo(920f, 589f, 920f, 680f)
                lineTo(860f, 680f)
                quadTo(860f, 522f, 749f, 411f)
                quadTo(638f, 300f, 480f, 300f)
                quadTo(322f, 300f, 211f, 411f)
                quadTo(100f, 522f, 100f, 680f)
                lineTo(40f, 680f)
                close()
                moveTo(160f, 680f)
                quadTo(160f, 546f, 253f, 453f)
                quadTo(346f, 360f, 480f, 360f)
                quadTo(614f, 360f, 707f, 453f)
                quadTo(800f, 546f, 800f, 680f)
                lineTo(740f, 680f)
                quadTo(740f, 571f, 664.5f, 495.5f)
                quadTo(589f, 420f, 480f, 420f)
                quadTo(371f, 420f, 295.5f, 495.5f)
                quadTo(220f, 571f, 220f, 680f)
                lineTo(160f, 680f)
                close()
            }
        }.build()
        return _Looks!!
    }

@Suppress("ObjectPropertyName")
private var _Looks: ImageVector? = null
