package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Crib: ImageVector
    get() {
        if (_Crib != null) {
            return _Crib!!
        }
        _Crib = ImageVector.Builder(
            name = "Crib",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 820f)
                quadTo(503f, 820f, 525.5f, 817f)
                quadTo(548f, 814f, 570f, 807f)
                lineTo(570f, 640f)
                lineTo(390f, 640f)
                lineTo(390f, 807f)
                quadTo(412f, 814f, 434.5f, 817f)
                quadTo(457f, 820f, 480f, 820f)
                close()
                moveTo(480f, 880f)
                quadTo(400f, 880f, 327f, 850f)
                quadTo(254f, 820f, 197f, 763f)
                lineTo(240f, 720f)
                quadTo(260f, 740f, 282.5f, 755f)
                quadTo(305f, 770f, 330f, 783f)
                lineTo(330f, 640f)
                lineTo(220f, 640f)
                quadTo(196f, 640f, 178f, 622f)
                quadTo(160f, 604f, 160f, 580f)
                lineTo(160f, 320f)
                quadTo(160f, 254f, 207f, 207f)
                quadTo(254f, 160f, 320f, 160f)
                lineTo(480f, 160f)
                lineTo(480f, 360f)
                lineTo(740f, 360f)
                quadTo(764f, 360f, 782f, 378f)
                quadTo(800f, 396f, 800f, 420f)
                lineTo(800f, 580f)
                quadTo(800f, 604f, 782f, 622f)
                quadTo(764f, 640f, 740f, 640f)
                lineTo(630f, 640f)
                lineTo(630f, 783f)
                quadTo(655f, 771f, 677f, 755f)
                quadTo(699f, 739f, 719f, 719f)
                lineTo(762f, 762f)
                quadTo(705f, 818f, 632.5f, 849f)
                quadTo(560f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _Crib!!
    }

@Suppress("ObjectPropertyName")
private var _Crib: ImageVector? = null
