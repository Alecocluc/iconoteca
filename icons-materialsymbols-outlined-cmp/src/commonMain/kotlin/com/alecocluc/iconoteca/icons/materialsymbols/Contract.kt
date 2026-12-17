package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Contract: ImageVector
    get() {
        if (_Contract != null) {
            return _Contract!!
        }
        _Contract = ImageVector.Builder(
            name = "Contract",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225f, 880f)
                quadTo(181.25f, 880f, 150.63f, 849.37f)
                quadTo(120f, 818.75f, 120f, 775f)
                lineTo(120f, 640f)
                lineTo(240f, 640f)
                lineTo(240f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 775f)
                quadTo(840f, 818.75f, 809.38f, 849.37f)
                quadTo(778.75f, 880f, 735f, 880f)
                lineTo(225f, 880f)
                close()
                moveTo(734.91f, 820f)
                quadTo(754f, 820f, 767f, 807.06f)
                quadTo(780f, 794.12f, 780f, 775f)
                lineTo(780f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 640f)
                lineTo(690f, 640f)
                lineTo(690f, 775f)
                quadTo(690f, 794.12f, 702.91f, 807.06f)
                quadTo(715.82f, 820f, 734.91f, 820f)
                close()
                moveTo(360f, 320f)
                lineTo(360f, 260f)
                lineTo(720f, 260f)
                lineTo(720f, 320f)
                lineTo(360f, 320f)
                close()
                moveTo(360f, 440f)
                lineTo(360f, 380f)
                lineTo(720f, 380f)
                lineTo(720f, 440f)
                lineTo(360f, 440f)
                close()
                moveTo(224f, 820f)
                lineTo(630f, 820f)
                lineTo(630f, 700f)
                lineTo(180f, 700f)
                lineTo(180f, 775f)
                quadTo(180f, 794.12f, 193f, 807.06f)
                quadTo(206f, 820f, 224f, 820f)
                close()
                moveTo(224f, 820f)
                lineTo(180f, 820f)
                lineTo(630f, 820f)
                lineTo(224f, 820f)
                close()
            }
        }.build()
        return _Contract!!
    }

@Suppress("ObjectPropertyName")
private var _Contract: ImageVector? = null
