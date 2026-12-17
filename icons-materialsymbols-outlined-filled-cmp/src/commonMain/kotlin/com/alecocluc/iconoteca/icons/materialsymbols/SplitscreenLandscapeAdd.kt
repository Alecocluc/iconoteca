package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SplitscreenLandscapeAdd: ImageVector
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
                moveTo(200f, 680f)
                lineTo(450f, 680f)
                lineTo(450f, 280f)
                lineTo(200f, 280f)
                lineTo(200f, 680f)
                close()
                moveTo(880f, 363f)
                lineTo(880f, 740f)
                quadTo(880f, 764.75f, 862.38f, 782.37f)
                quadTo(844.75f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(652f, 160f)
                quadTo(650f, 168f, 650f, 175f)
                lineTo(650f, 189.5f)
                quadTo(650f, 215f, 656.5f, 237.5f)
                quadTo(663f, 260f, 674f, 280f)
                lineTo(510f, 280f)
                lineTo(510f, 680f)
                lineTo(760f, 680f)
                lineTo(760f, 356f)
                quadTo(776f, 363f, 793f, 366.5f)
                quadTo(810f, 370f, 829f, 370f)
                quadTo(842.43f, 370f, 855.21f, 368.5f)
                quadTo(868f, 367f, 880f, 363f)
                close()
            }
        }.build()
        return _SplitscreenLandscapeAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SplitscreenLandscapeAdd: ImageVector? = null
