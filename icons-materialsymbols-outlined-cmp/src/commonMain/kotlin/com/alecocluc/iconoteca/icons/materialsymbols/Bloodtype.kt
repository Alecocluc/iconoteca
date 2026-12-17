package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Bloodtype: ImageVector
    get() {
        if (_Bloodtype != null) {
            return _Bloodtype!!
        }
        _Bloodtype = ImageVector.Builder(
            name = "Bloodtype",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.5f, 786f)
                quadTo(160f, 692f, 160f, 552f)
                quadTo(160f, 452f, 239.5f, 334.5f)
                quadTo(319f, 217f, 480f, 80f)
                quadTo(641f, 217f, 720.5f, 334.5f)
                quadTo(800f, 452f, 800f, 552f)
                quadTo(800f, 692f, 708.5f, 786f)
                quadTo(617f, 880f, 480f, 880f)
                quadTo(343f, 880f, 251.5f, 786f)
                close()
                moveTo(666f, 743.5f)
                quadTo(740f, 667f, 740f, 551.68f)
                quadTo(740f, 473f, 673.5f, 372.5f)
                quadTo(607f, 272f, 480f, 160f)
                quadTo(353f, 272f, 286.5f, 372.5f)
                quadTo(220f, 473f, 220f, 551.68f)
                quadTo(220f, 667f, 294f, 743.5f)
                quadTo(368f, 820f, 480f, 820f)
                quadTo(592f, 820f, 666f, 743.5f)
                close()
                moveTo(360f, 700f)
                lineTo(600f, 700f)
                lineTo(600f, 640f)
                lineTo(360f, 640f)
                lineTo(360f, 700f)
                close()
                moveTo(450f, 600f)
                lineTo(510f, 600f)
                lineTo(510f, 510f)
                lineTo(600f, 510f)
                lineTo(600f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 360f)
                lineTo(450f, 360f)
                lineTo(450f, 450f)
                lineTo(360f, 450f)
                lineTo(360f, 510f)
                lineTo(450f, 510f)
                lineTo(450f, 600f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Bloodtype!!
    }

@Suppress("ObjectPropertyName")
private var _Bloodtype: ImageVector? = null
