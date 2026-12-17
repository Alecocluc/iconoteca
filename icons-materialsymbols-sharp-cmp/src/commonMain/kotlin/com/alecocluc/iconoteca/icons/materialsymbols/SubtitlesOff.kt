package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SubtitlesOff: ImageVector
    get() {
        if (_SubtitlesOff != null) {
            return _SubtitlesOff!!
        }
        _SubtitlesOff = ImageVector.Builder(
            name = "SubtitlesOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(162f, 160f)
                lineTo(222f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(659f, 740f)
                lineTo(527f, 610f)
                lineTo(240f, 610f)
                lineTo(240f, 550f)
                lineTo(468f, 550f)
                lineTo(41f, 123f)
                lineTo(83f, 81f)
                lineTo(877f, 876f)
                lineTo(835f, 918f)
                lineTo(717f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(820f, 734f)
                lineTo(820f, 220f)
                lineTo(308f, 220f)
                lineTo(248f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 794f)
                lineTo(820f, 734f)
                close()
                moveTo(578f, 490f)
                lineTo(518f, 430f)
                lineTo(720f, 430f)
                lineTo(720f, 490f)
                lineTo(578f, 490f)
                close()
                moveTo(240f, 490f)
                lineTo(240f, 430f)
                lineTo(300f, 430f)
                lineTo(300f, 490f)
                lineTo(240f, 490f)
                close()
                moveTo(564f, 476f)
                close()
                moveTo(400f, 481f)
                close()
            }
        }.build()
        return _SubtitlesOff!!
    }

@Suppress("ObjectPropertyName")
private var _SubtitlesOff: ImageVector? = null
