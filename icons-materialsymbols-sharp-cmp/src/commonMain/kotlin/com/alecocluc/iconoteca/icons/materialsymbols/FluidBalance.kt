package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FluidBalance: ImageVector
    get() {
        if (_FluidBalance != null) {
            return _FluidBalance!!
        }
        _FluidBalance = ImageVector.Builder(
            name = "FluidBalance",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 800f)
                lineTo(72f, 160f)
                lineTo(888f, 160f)
                lineTo(888f, 220f)
                lineTo(132f, 220f)
                lineTo(132f, 740f)
                lineTo(480f, 740f)
                lineTo(480f, 800f)
                lineTo(72f, 800f)
                close()
                moveTo(132f, 740f)
                lineTo(132f, 220f)
                lineTo(132f, 740f)
                close()
                moveTo(880f, 880f)
                lineTo(690f, 880f)
                lineTo(690f, 758f)
                quadTo(617f, 747f, 568.5f, 691.5f)
                quadTo(520f, 636f, 520f, 560f)
                lineTo(520f, 280f)
                lineTo(920f, 280f)
                lineTo(920f, 560f)
                quadTo(920f, 636f, 871f, 691.5f)
                quadTo(822f, 747f, 750f, 758f)
                lineTo(750f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                close()
                moveTo(790f, 530f)
                lineTo(865f, 530f)
                lineTo(865f, 335f)
                lineTo(575f, 335f)
                lineTo(575f, 450f)
                lineTo(630f, 450f)
                quadTo(660.49f, 450f, 687.74f, 464f)
                quadTo(715f, 478f, 734f, 502f)
                quadTo(744f, 516f, 758.5f, 523f)
                quadTo(773f, 530f, 790f, 530f)
                close()
                moveTo(720f, 705f)
                quadTo(773f, 705f, 812f, 672.5f)
                quadTo(851f, 640f, 862f, 590f)
                lineTo(790f, 590f)
                quadTo(759.15f, 590f, 731.58f, 576.5f)
                quadTo(704f, 563f, 686f, 538f)
                quadTo(675.41f, 525.17f, 660.71f, 517.58f)
                quadTo(646f, 510f, 630f, 510f)
                lineTo(575f, 510f)
                lineTo(575f, 560f)
                quadTo(575f, 621f, 617f, 663f)
                quadTo(659f, 705f, 720f, 705f)
                close()
                moveTo(686f, 502f)
                close()
                moveTo(240f, 420f)
                lineTo(460f, 420f)
                lineTo(460f, 360f)
                lineTo(240f, 360f)
                lineTo(240f, 420f)
                close()
                moveTo(240f, 600f)
                lineTo(460f, 600f)
                lineTo(460f, 540f)
                lineTo(240f, 540f)
                lineTo(240f, 600f)
                close()
            }
        }.build()
        return _FluidBalance!!
    }

@Suppress("ObjectPropertyName")
private var _FluidBalance: ImageVector? = null
