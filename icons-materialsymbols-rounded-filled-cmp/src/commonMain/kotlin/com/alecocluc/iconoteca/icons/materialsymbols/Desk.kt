package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Desk: ImageVector
    get() {
        if (_Desk != null) {
            return _Desk!!
        }
        _Desk = ImageVector.Builder(
            name = "Desk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 690f)
                lineTo(80f, 300f)
                quadTo(80f, 275.25f, 97.63f, 257.62f)
                quadTo(115.25f, 240f, 140f, 240f)
                lineTo(820f, 240f)
                quadTo(844.75f, 240f, 862.38f, 257.62f)
                quadTo(880f, 275.25f, 880f, 300f)
                lineTo(880f, 690f)
                quadTo(880f, 702.75f, 871.32f, 711.37f)
                quadTo(862.65f, 720f, 849.82f, 720f)
                quadTo(837f, 720f, 828.5f, 711.37f)
                quadTo(820f, 702.75f, 820f, 690f)
                lineTo(820f, 620f)
                lineTo(630f, 620f)
                lineTo(630f, 690f)
                quadTo(630f, 702.75f, 621.32f, 711.37f)
                quadTo(612.65f, 720f, 599.82f, 720f)
                quadTo(587f, 720f, 578.5f, 711.37f)
                quadTo(570f, 702.75f, 570f, 690f)
                lineTo(570f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 690f)
                quadTo(140f, 702.75f, 131.32f, 711.37f)
                quadTo(122.65f, 720f, 109.82f, 720f)
                quadTo(97f, 720f, 88.5f, 711.37f)
                quadTo(80f, 702.75f, 80f, 690f)
                close()
                moveTo(630f, 400f)
                lineTo(820f, 400f)
                lineTo(820f, 300f)
                lineTo(630f, 300f)
                lineTo(630f, 400f)
                close()
                moveTo(630f, 560f)
                lineTo(820f, 560f)
                lineTo(820f, 460f)
                lineTo(630f, 460f)
                lineTo(630f, 560f)
                close()
            }
        }.build()
        return _Desk!!
    }

@Suppress("ObjectPropertyName")
private var _Desk: ImageVector? = null
