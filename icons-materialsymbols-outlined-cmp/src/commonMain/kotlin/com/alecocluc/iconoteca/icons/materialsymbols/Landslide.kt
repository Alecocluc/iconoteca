package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Landslide: ImageVector
    get() {
        if (_Landslide != null) {
            return _Landslide!!
        }
        _Landslide = ImageVector.Builder(
            name = "Landslide",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(880f, 880f)
                lineTo(640f, 560f)
                lineTo(440f, 480f)
                lineTo(320f, 320f)
                lineTo(80f, 320f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(140f, 719f)
                lineTo(240f, 751f)
                lineTo(615f, 627f)
                lineTo(760f, 820f)
                lineTo(140f, 820f)
                close()
                moveTo(240f, 689f)
                lineTo(140f, 655f)
                lineTo(140f, 559f)
                lineTo(240f, 591f)
                lineTo(413f, 535f)
                lineTo(535f, 590f)
                lineTo(240f, 689f)
                close()
                moveTo(740f, 560f)
                lineTo(920f, 480f)
                lineTo(920f, 320f)
                lineTo(740f, 280f)
                lineTo(640f, 360f)
                lineTo(640f, 480f)
                lineTo(740f, 560f)
                close()
                moveTo(240f, 529f)
                lineTo(140f, 495f)
                lineTo(140f, 380f)
                lineTo(290f, 380f)
                lineTo(372f, 485f)
                lineTo(240f, 529f)
                close()
                moveTo(748f, 502f)
                lineTo(690f, 457f)
                lineTo(690f, 384f)
                lineTo(753f, 334f)
                lineTo(870f, 360f)
                lineTo(870f, 447f)
                lineTo(748f, 502f)
                close()
                moveTo(480f, 320f)
                lineTo(680f, 240f)
                lineTo(680f, 40f)
                lineTo(480f, 0f)
                lineTo(360f, 80f)
                lineTo(360f, 240f)
                lineTo(480f, 320f)
                close()
                moveTo(485f, 264f)
                lineTo(410f, 213f)
                lineTo(410f, 107f)
                lineTo(491f, 53f)
                lineTo(630f, 81f)
                lineTo(630f, 206f)
                lineTo(485f, 264f)
                close()
            }
        }.build()
        return _Landslide!!
    }

@Suppress("ObjectPropertyName")
private var _Landslide: ImageVector? = null
