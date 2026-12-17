package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SubtitlesOff: ImageVector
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
                moveTo(720f, 430f)
                lineTo(517f, 430f)
                lineTo(248f, 160f)
                lineTo(820f, 160f)
                quadTo(843f, 160f, 861.5f, 178.5f)
                quadTo(880f, 197f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 752f, 878f, 763f)
                quadTo(876f, 774f, 871f, 785f)
                lineTo(577f, 490f)
                lineTo(720f, 490f)
                lineTo(720f, 430f)
                close()
                moveTo(835f, 918f)
                lineTo(717f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(140f, 223f)
                lineTo(41f, 123f)
                lineTo(83f, 81f)
                lineTo(877f, 876f)
                lineTo(835f, 918f)
                close()
                moveTo(240f, 490f)
                lineTo(300f, 490f)
                lineTo(300f, 430f)
                lineTo(240f, 430f)
                lineTo(240f, 490f)
                close()
                moveTo(468f, 550f)
                lineTo(240f, 550f)
                lineTo(240f, 610f)
                lineTo(529f, 610f)
                lineTo(468f, 550f)
                close()
            }
        }.build()
        return _SubtitlesOff!!
    }

@Suppress("ObjectPropertyName")
private var _SubtitlesOff: ImageVector? = null
