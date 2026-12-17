package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FluidBalance: ImageVector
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
                moveTo(132f, 800f)
                quadTo(108f, 800f, 90f, 782f)
                quadTo(72f, 764f, 72f, 740f)
                lineTo(72f, 220f)
                quadTo(72f, 196f, 90f, 178f)
                quadTo(108f, 160f, 132f, 160f)
                lineTo(828f, 160f)
                quadTo(852f, 160f, 870f, 178f)
                quadTo(888f, 196f, 888f, 220f)
                lineTo(580f, 220f)
                quadTo(529f, 220f, 494.5f, 255f)
                quadTo(460f, 290f, 460f, 340f)
                lineTo(460f, 360f)
                lineTo(240f, 360f)
                lineTo(240f, 420f)
                lineTo(460f, 420f)
                lineTo(460f, 540f)
                lineTo(240f, 540f)
                lineTo(240f, 600f)
                lineTo(463f, 600f)
                quadTo(474f, 669f, 515f, 721.5f)
                quadTo(556f, 774f, 619f, 800f)
                lineTo(132f, 800f)
                close()
                moveTo(750f, 880f)
                quadTo(725.25f, 880f, 707.63f, 862.37f)
                quadTo(690f, 844.75f, 690f, 820f)
                lineTo(690f, 758f)
                quadTo(617f, 747f, 568.5f, 691.5f)
                quadTo(520f, 636f, 520f, 560f)
                lineTo(520f, 340f)
                quadTo(520f, 315.25f, 537.25f, 297.62f)
                quadTo(554.5f, 280f, 580f, 280f)
                lineTo(860f, 280f)
                quadTo(884.75f, 280f, 902.38f, 297.62f)
                quadTo(920f, 315.25f, 920f, 340f)
                lineTo(920f, 560f)
                quadTo(920f, 636f, 871f, 691.5f)
                quadTo(822f, 747f, 750f, 758f)
                lineTo(750f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(750f, 880f)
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
            }
        }.build()
        return _FluidBalance!!
    }

@Suppress("ObjectPropertyName")
private var _FluidBalance: ImageVector? = null
