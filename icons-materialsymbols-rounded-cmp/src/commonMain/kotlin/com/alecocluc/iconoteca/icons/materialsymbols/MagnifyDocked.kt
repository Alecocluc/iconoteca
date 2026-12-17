package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MagnifyDocked: ImageVector
    get() {
        if (_MagnifyDocked != null) {
            return _MagnifyDocked!!
        }
        _MagnifyDocked = ImageVector.Builder(
            name = "MagnifyDocked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 700f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 740f)
                lineTo(140f, 700f)
                close()
                moveTo(570f, 460f)
                lineTo(570f, 520f)
                quadTo(570f, 532.75f, 578.68f, 541.37f)
                quadTo(587.35f, 550f, 600.18f, 550f)
                quadTo(613f, 550f, 621.5f, 541.37f)
                quadTo(630f, 532.75f, 630f, 520f)
                lineTo(630f, 460f)
                lineTo(690f, 460f)
                quadTo(702.75f, 460f, 711.38f, 451.32f)
                quadTo(720f, 442.65f, 720f, 429.82f)
                quadTo(720f, 417f, 711.38f, 408.5f)
                quadTo(702.75f, 400f, 690f, 400f)
                lineTo(630f, 400f)
                lineTo(630f, 340f)
                quadTo(630f, 327.25f, 621.32f, 318.62f)
                quadTo(612.65f, 310f, 599.82f, 310f)
                quadTo(587f, 310f, 578.5f, 318.62f)
                quadTo(570f, 327.25f, 570f, 340f)
                lineTo(570f, 400f)
                lineTo(510f, 400f)
                quadTo(497.25f, 400f, 488.63f, 408.68f)
                quadTo(480f, 417.35f, 480f, 430.18f)
                quadTo(480f, 443f, 488.63f, 451.5f)
                quadTo(497.25f, 460f, 510f, 460f)
                lineTo(570f, 460f)
                close()
                moveTo(140f, 640f)
                lineTo(820f, 640f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 640f)
                close()
            }
        }.build()
        return _MagnifyDocked!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyDocked: ImageVector? = null
