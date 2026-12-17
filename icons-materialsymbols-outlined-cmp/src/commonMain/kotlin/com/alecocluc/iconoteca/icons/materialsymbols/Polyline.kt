package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Polyline: ImageVector
    get() {
        if (_Polyline != null) {
            return _Polyline!!
        }
        _Polyline = ImageVector.Builder(
            name = "Polyline",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(620f, 880f)
                lineTo(620f, 785f)
                lineTo(310f, 630f)
                lineTo(120f, 630f)
                lineTo(120f, 410f)
                lineTo(295f, 410f)
                lineTo(420f, 270f)
                lineTo(420f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 300f)
                lineTo(474f, 300f)
                lineTo(340f, 450f)
                lineTo(340f, 579f)
                lineTo(620f, 718f)
                lineTo(620f, 660f)
                lineTo(840f, 660f)
                lineTo(840f, 880f)
                lineTo(620f, 880f)
                close()
                moveTo(480f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(480f, 140f)
                lineTo(480f, 240f)
                close()
                moveTo(180f, 570f)
                lineTo(280f, 570f)
                lineTo(280f, 470f)
                lineTo(180f, 470f)
                lineTo(180f, 570f)
                close()
                moveTo(680f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 720f)
                lineTo(680f, 720f)
                lineTo(680f, 820f)
                close()
                moveTo(530f, 190f)
                close()
                moveTo(230f, 520f)
                close()
                moveTo(730f, 770f)
                close()
            }
        }.build()
        return _Polyline!!
    }

@Suppress("ObjectPropertyName")
private var _Polyline: ImageVector? = null
