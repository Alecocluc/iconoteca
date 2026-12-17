package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AttachFileAdd: ImageVector
    get() {
        if (_AttachFileAdd != null) {
            return _AttachFileAdd!!
        }
        _AttachFileAdd = ImageVector.Builder(
            name = "AttachFileAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(660f, 480f)
                lineTo(660f, 244f)
                lineTo(720f, 244f)
                lineTo(720f, 480f)
                lineTo(660f, 480f)
                close()
                moveTo(430f, 707f)
                quadTo(404f, 695f, 387f, 670.53f)
                quadTo(370f, 646.06f, 370f, 614f)
                lineTo(370f, 244f)
                lineTo(430f, 244f)
                lineTo(430f, 707f)
                close()
                moveTo(473f, 880f)
                quadTo(369.83f, 880f, 297.42f, 808.5f)
                quadTo(225f, 737f, 225f, 634f)
                lineTo(225f, 254f)
                quadTo(225f, 181.5f, 276.5f, 130.75f)
                quadTo(328f, 80f, 400f, 80f)
                quadTo(472f, 80f, 523.5f, 130.75f)
                quadTo(575f, 181.5f, 575f, 254f)
                lineTo(575f, 600f)
                lineTo(515f, 600f)
                lineTo(515f, 254f)
                quadTo(515f, 206f, 481.5f, 173f)
                quadTo(448f, 140f, 399.79f, 140f)
                quadTo(351.58f, 140f, 318.29f, 173.06f)
                quadTo(285f, 206.12f, 285f, 254f)
                lineTo(285f, 634f)
                quadTo(285f, 712f, 339.97f, 766f)
                quadTo(394.94f, 820f, 473f, 820f)
                quadTo(510f, 820f, 542.5f, 807f)
                quadTo(575f, 794f, 600f, 771f)
                lineTo(600f, 845f)
                quadTo(572f, 862f, 540f, 871f)
                quadTo(508f, 880f, 473f, 880f)
                close()
                moveTo(660f, 840f)
                lineTo(660f, 720f)
                lineTo(540f, 720f)
                lineTo(540f, 660f)
                lineTo(660f, 660f)
                lineTo(660f, 540f)
                lineTo(720f, 540f)
                lineTo(720f, 660f)
                lineTo(840f, 660f)
                lineTo(840f, 720f)
                lineTo(720f, 720f)
                lineTo(720f, 840f)
                lineTo(660f, 840f)
                close()
            }
        }.build()
        return _AttachFileAdd!!
    }

@Suppress("ObjectPropertyName")
private var _AttachFileAdd: ImageVector? = null
