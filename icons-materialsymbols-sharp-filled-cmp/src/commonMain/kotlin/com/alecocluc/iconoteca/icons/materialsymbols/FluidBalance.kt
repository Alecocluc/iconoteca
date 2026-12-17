package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FluidBalance: ImageVector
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
                lineTo(460f, 220f)
                lineTo(460f, 360f)
                lineTo(240f, 360f)
                lineTo(240f, 420f)
                lineTo(460f, 420f)
                lineTo(460f, 540f)
                lineTo(240f, 540f)
                lineTo(240f, 600f)
                lineTo(463f, 600f)
                quadTo(469f, 669f, 513.5f, 721.5f)
                quadTo(558f, 774f, 622f, 800f)
                lineTo(72f, 800f)
                close()
                moveTo(690f, 880f)
                lineTo(690f, 758f)
                quadTo(616f, 747f, 568f, 691f)
                quadTo(520f, 635f, 520f, 560f)
                lineTo(520f, 280f)
                lineTo(920f, 280f)
                lineTo(920f, 560f)
                quadTo(920f, 635f, 872f, 691f)
                quadTo(824f, 747f, 750f, 758f)
                lineTo(750f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(690f, 880f)
                close()
                moveTo(790f, 530f)
                lineTo(865f, 530f)
                lineTo(865f, 335f)
                lineTo(575f, 335f)
                lineTo(575f, 450f)
                lineTo(630f, 450f)
                quadTo(660.64f, 450f, 688.04f, 463.93f)
                quadTo(715.43f, 477.86f, 734f, 502f)
                quadTo(744f, 516f, 758.5f, 523f)
                quadTo(773f, 530f, 790f, 530f)
                close()
            }
        }.build()
        return _FluidBalance!!
    }

@Suppress("ObjectPropertyName")
private var _FluidBalance: ImageVector? = null
