package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NoSim: ImageVector
    get() {
        if (_NoSim != null) {
            return _NoSim!!
        }
        _NoSim = ImageVector.Builder(
            name = "NoSim",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800f, 723f)
                lineTo(740f, 663f)
                lineTo(740f, 140f)
                lineTo(427f, 140f)
                lineTo(322f, 245f)
                lineTo(278f, 201f)
                lineTo(399f, 80f)
                lineTo(740f, 80f)
                quadTo(764.75f, 80f, 782.38f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 723f)
                close()
                moveTo(846f, 938f)
                lineTo(242f, 333f)
                lineTo(220f, 355f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 748f)
                lineTo(800f, 808f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 325f)
                lineTo(197f, 289f)
                lineTo(39f, 131f)
                lineTo(81f, 89f)
                lineTo(888f, 896f)
                lineTo(846f, 938f)
                close()
                moveTo(535f, 458f)
                close()
                moveTo(489f, 580f)
                close()
            }
        }.build()
        return _NoSim!!
    }

@Suppress("ObjectPropertyName")
private var _NoSim: ImageVector? = null
