package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FilterFrames: ImageVector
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
                quadTo(80f, 844f, 80f, 820.05f)
                lineTo(80f, 220.88f)
                quadTo(80f, 196.93f, 98f, 178.97f)
                quadTo(116f, 161f, 140f, 161f)
                lineTo(320f, 161f)
                lineTo(459f, 21f)
                quadTo(468f, 12f, 480f, 12f)
                quadTo(492f, 12f, 501f, 21f)
                lineTo(640f, 160.62f)
                lineTo(820f, 160.62f)
                quadTo(844f, 160.62f, 862f, 178.73f)
                quadTo(880f, 196.84f, 880f, 221f)
                lineTo(880f, 820.06f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 221f)
                lineTo(140f, 221f)
                lineTo(140f, 820f)
                close()
                moveTo(240f, 690.1f)
                lineTo(240f, 350.9f)
                quadTo(240f, 338.19f, 248.63f, 329.6f)
                quadTo(257.25f, 321f, 270f, 321f)
                lineTo(690f, 321f)
                quadTo(702.75f, 321f, 711.38f, 329.6f)
                quadTo(720f, 338.19f, 720f, 350.9f)
                lineTo(720f, 690.1f)
                quadTo(720f, 702.81f, 711.38f, 711.4f)
                quadTo(702.75f, 720f, 690f, 720f)
                lineTo(270f, 720f)
                quadTo(257.25f, 720f, 248.63f, 711.4f)
                quadTo(240f, 702.81f, 240f, 690.1f)
                close()
            }
        }.build()
        return _FilterFrames!!
    }

@Suppress("ObjectPropertyName")
private var _FilterFrames: ImageVector? = null
