package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Subtitles: ImageVector
    get() {
        if (_Subtitles != null) {
            return _Subtitles!!
        }
        _Subtitles = ImageVector.Builder(
            name = "Subtitles",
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
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(270f, 610f)
                lineTo(570f, 610f)
                quadTo(582.75f, 610f, 591.38f, 601.32f)
                quadTo(600f, 592.65f, 600f, 579.82f)
                quadTo(600f, 567f, 591.38f, 558.5f)
                quadTo(582.75f, 550f, 570f, 550f)
                lineTo(270f, 550f)
                quadTo(257.25f, 550f, 248.63f, 558.68f)
                quadTo(240f, 567.35f, 240f, 580.18f)
                quadTo(240f, 593f, 248.63f, 601.5f)
                quadTo(257.25f, 610f, 270f, 610f)
                close()
                moveTo(390f, 490f)
                lineTo(690f, 490f)
                quadTo(702.75f, 490f, 711.38f, 481.32f)
                quadTo(720f, 472.65f, 720f, 459.82f)
                quadTo(720f, 447f, 711.38f, 438.5f)
                quadTo(702.75f, 430f, 690f, 430f)
                lineTo(390f, 430f)
                quadTo(377.25f, 430f, 368.63f, 438.68f)
                quadTo(360f, 447.35f, 360f, 460.18f)
                quadTo(360f, 473f, 368.63f, 481.5f)
                quadTo(377.25f, 490f, 390f, 490f)
                close()
                moveTo(291.5f, 481.32f)
                quadTo(300f, 472.65f, 300f, 459.82f)
                quadTo(300f, 447f, 291.32f, 438.5f)
                quadTo(282.65f, 430f, 269.82f, 430f)
                quadTo(257f, 430f, 248.5f, 438.68f)
                quadTo(240f, 447.35f, 240f, 460.18f)
                quadTo(240f, 473f, 248.68f, 481.5f)
                quadTo(257.35f, 490f, 270.18f, 490f)
                quadTo(283f, 490f, 291.5f, 481.32f)
                close()
                moveTo(711.5f, 601.32f)
                quadTo(720f, 592.65f, 720f, 579.82f)
                quadTo(720f, 567f, 711.32f, 558.5f)
                quadTo(702.65f, 550f, 689.82f, 550f)
                quadTo(677f, 550f, 668.5f, 558.68f)
                quadTo(660f, 567.35f, 660f, 580.18f)
                quadTo(660f, 593f, 668.68f, 601.5f)
                quadTo(677.35f, 610f, 690.18f, 610f)
                quadTo(703f, 610f, 711.5f, 601.32f)
                close()
            }
        }.build()
        return _Subtitles!!
    }

@Suppress("ObjectPropertyName")
private var _Subtitles: ImageVector? = null
