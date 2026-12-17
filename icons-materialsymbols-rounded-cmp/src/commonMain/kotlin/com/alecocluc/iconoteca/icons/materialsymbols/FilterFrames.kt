package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FilterFrames: ImageVector
    get() {
        if (_FilterFrames != null) {
            return _FilterFrames!!
        }
        _FilterFrames = ImageVector.Builder(
            name = "FilterFrames",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(320f, 160f)
                lineTo(459f, 21f)
                quadTo(468f, 12f, 480f, 12f)
                quadTo(492f, 12f, 501f, 21f)
                lineTo(640f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 820f)
                close()
                moveTo(240f, 690f)
                lineTo(240f, 350f)
                quadTo(240f, 337.25f, 248.63f, 328.62f)
                quadTo(257.25f, 320f, 270f, 320f)
                lineTo(690f, 320f)
                quadTo(702.75f, 320f, 711.38f, 328.62f)
                quadTo(720f, 337.25f, 720f, 350f)
                lineTo(720f, 690f)
                quadTo(720f, 702.75f, 711.38f, 711.37f)
                quadTo(702.75f, 720f, 690f, 720f)
                lineTo(270f, 720f)
                quadTo(257.25f, 720f, 248.63f, 711.37f)
                quadTo(240f, 702.75f, 240f, 690f)
                close()
                moveTo(300f, 660f)
                lineTo(660f, 660f)
                lineTo(660f, 380f)
                lineTo(300f, 380f)
                lineTo(300f, 660f)
                close()
                moveTo(480f, 521f)
                close()
            }
        }.build()
        return _FilterFrames!!
    }

@Suppress("ObjectPropertyName")
private var _FilterFrames: ImageVector? = null
