package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SplitscreenLandscapeAdd: ImageVector
    get() {
        if (_SplitscreenLandscapeAdd != null) {
            return _SplitscreenLandscapeAdd!!
        }
        _SplitscreenLandscapeAdd = ImageVector.Builder(
            name = "SplitscreenLandscapeAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 680f)
                lineTo(760f, 680f)
                lineTo(760f, 280f)
                lineTo(510f, 280f)
                lineTo(510f, 680f)
                close()
                moveTo(200f, 680f)
                lineTo(450f, 680f)
                lineTo(450f, 280f)
                lineTo(200f, 280f)
                lineTo(200f, 680f)
                close()
                moveTo(800f, 310f)
                lineTo(800f, 220f)
                lineTo(710f, 220f)
                lineTo(710f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 70f)
                lineTo(860f, 70f)
                lineTo(860f, 160f)
                lineTo(950f, 160f)
                lineTo(950f, 220f)
                lineTo(860f, 220f)
                lineTo(860f, 310f)
                lineTo(800f, 310f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(880f, 371f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(650f, 160f)
                lineTo(650f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 371f)
                lineTo(880f, 371f)
                close()
            }
        }.build()
        return _SplitscreenLandscapeAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SplitscreenLandscapeAdd: ImageVector? = null
