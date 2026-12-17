package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Crib: ImageVector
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
                moveTo(480.33f, 880f)
                quadTo(409f, 880f, 343f, 856f)
                quadTo(277f, 832f, 223f, 787f)
                quadTo(211.63f, 777.96f, 210.81f, 763.98f)
                quadTo(210f, 750f, 219f, 741f)
                quadTo(228f, 732f, 240.5f, 732.5f)
                quadTo(253f, 733f, 264f, 741f)
                quadTo(279.09f, 753.25f, 296.06f, 763.75f)
                quadTo(313.03f, 774.25f, 330f, 783f)
                lineTo(330f, 640f)
                lineTo(220f, 640f)
                quadTo(196f, 640f, 178f, 622f)
                quadTo(160f, 604f, 160f, 580f)
                lineTo(160f, 320f)
                quadTo(160f, 254f, 207f, 207f)
                quadTo(254f, 160f, 320f, 160f)
                lineTo(450f, 160f)
                quadTo(462.75f, 160f, 471.38f, 168.62f)
                quadTo(480f, 177.25f, 480f, 190f)
                lineTo(480f, 360f)
                lineTo(740f, 360f)
                quadTo(764f, 360f, 782f, 378f)
                quadTo(800f, 396f, 800f, 420f)
                lineTo(800f, 580f)
                quadTo(800f, 604f, 782f, 622f)
                quadTo(764f, 640f, 740f, 640f)
                lineTo(630f, 640f)
                lineTo(630f, 783f)
                quadTo(648f, 774f, 665f, 763f)
                quadTo(682f, 752f, 697f, 739f)
                quadTo(707f, 731f, 719.5f, 731f)
                quadTo(732f, 731f, 741f, 740f)
                quadTo(750f, 749.33f, 749.5f, 762.17f)
                quadTo(749f, 775f, 739f, 783f)
                quadTo(685f, 829f, 618.33f, 854.5f)
                quadTo(551.65f, 880f, 480.33f, 880f)
                close()
                moveTo(480.25f, 820f)
                quadTo(503f, 820f, 525.5f, 817f)
                quadTo(548f, 814f, 570f, 807f)
                lineTo(570f, 640f)
                lineTo(390f, 640f)
                lineTo(390f, 807f)
                quadTo(412f, 814f, 434.75f, 817f)
                quadTo(457.5f, 820f, 480.25f, 820f)
                close()
                moveTo(220f, 580f)
                lineTo(740f, 580f)
                lineTo(740f, 420f)
                lineTo(420f, 420f)
                lineTo(420f, 220f)
                lineTo(320f, 220f)
                quadTo(278f, 220f, 249f, 249f)
                quadTo(220f, 278f, 220f, 320f)
                lineTo(220f, 580f)
                close()
                moveTo(420f, 420f)
                close()
            }
        }.build()
        return _Crib!!
    }

@Suppress("ObjectPropertyName")
private var _Crib: ImageVector? = null
