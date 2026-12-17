package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Kettle: ImageVector
    get() {
        if (_Kettle != null) {
            return _Kettle!!
        }
        _Kettle = ImageVector.Builder(
            name = "Kettle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 760f)
                lineTo(250f, 227f)
                lineTo(140f, 80f)
                lineTo(720f, 80f)
                lineTo(720f, 210f)
                lineTo(820f, 210f)
                quadTo(844.75f, 210f, 862.38f, 227.62f)
                quadTo(880f, 245.25f, 880f, 270f)
                lineTo(880f, 490f)
                quadTo(880f, 514.75f, 862.38f, 532.37f)
                quadTo(844.75f, 550f, 820f, 550f)
                lineTo(720f, 550f)
                lineTo(720f, 760f)
                lineTo(250f, 760f)
                close()
                moveTo(310f, 700f)
                lineTo(660f, 700f)
                lineTo(660f, 140f)
                lineTo(260f, 140f)
                lineTo(310f, 205f)
                lineTo(310f, 700f)
                close()
                moveTo(720f, 490f)
                lineTo(820f, 490f)
                lineTo(820f, 270f)
                lineTo(720f, 270f)
                lineTo(720f, 490f)
                close()
                moveTo(500f, 640f)
                lineTo(600f, 640f)
                lineTo(600f, 200f)
                lineTo(500f, 200f)
                lineTo(500f, 640f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 820f)
                lineTo(840f, 820f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(460f, 420f)
                close()
            }
        }.build()
        return _Kettle!!
    }

@Suppress("ObjectPropertyName")
private var _Kettle: ImageVector? = null
