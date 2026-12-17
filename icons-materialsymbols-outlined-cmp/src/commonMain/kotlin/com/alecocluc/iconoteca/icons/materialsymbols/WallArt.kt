package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WallArt: ImageVector
    get() {
        if (_WallArt != null) {
            return _WallArt!!
        }
        _WallArt = ImageVector.Builder(
            name = "WallArt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(141f, 880f)
                quadTo(117f, 880f, 99f, 862f)
                quadTo(81f, 844f, 81f, 820f)
                lineTo(81f, 300f)
                quadTo(81f, 276f, 99f, 258f)
                quadTo(117f, 240f, 141f, 240f)
                lineTo(321f, 240f)
                lineTo(481f, 80f)
                lineTo(641f, 240f)
                lineTo(821f, 240f)
                quadTo(845f, 240f, 863f, 258f)
                quadTo(881f, 276f, 881f, 300f)
                lineTo(881f, 820f)
                quadTo(881f, 844f, 863f, 862f)
                quadTo(845f, 880f, 821f, 880f)
                lineTo(141f, 880f)
                close()
                moveTo(141f, 820f)
                lineTo(821f, 820f)
                lineTo(821f, 300f)
                lineTo(141f, 300f)
                lineTo(141f, 820f)
                close()
                moveTo(254f, 720f)
                lineTo(714f, 720f)
                lineTo(572f, 533f)
                lineTo(446f, 700f)
                lineTo(354f, 586f)
                lineTo(254f, 720f)
                close()
                moveTo(735.5f, 495.38f)
                quadTo(750f, 480.76f, 750f, 459.88f)
                quadTo(750f, 439f, 735.38f, 424.5f)
                quadTo(720.76f, 410f, 699.88f, 410f)
                quadTo(679f, 410f, 664.5f, 424.62f)
                quadTo(650f, 439.24f, 650f, 460.12f)
                quadTo(650f, 481f, 664.62f, 495.5f)
                quadTo(679.24f, 510f, 700.12f, 510f)
                quadTo(721f, 510f, 735.5f, 495.38f)
                close()
                moveTo(387f, 240f)
                lineTo(575f, 240f)
                lineTo(481f, 146f)
                lineTo(387f, 240f)
                close()
                moveTo(141f, 820f)
                lineTo(141f, 300f)
                lineTo(141f, 820f)
                close()
            }
        }.build()
        return _WallArt!!
    }

@Suppress("ObjectPropertyName")
private var _WallArt: ImageVector? = null
