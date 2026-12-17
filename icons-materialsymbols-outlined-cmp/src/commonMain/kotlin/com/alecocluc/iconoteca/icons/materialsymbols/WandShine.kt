package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WandShine: ImageVector
    get() {
        if (_WandShine != null) {
            return _WandShine!!
        }
        _WandShine = ImageVector.Builder(
            name = "WandShine",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(341f, 304f)
                lineTo(215f, 179f)
                lineTo(258f, 136f)
                lineTo(384f, 262f)
                lineTo(341f, 304f)
                close()
                moveTo(490f, 214f)
                lineTo(490f, 44f)
                lineTo(550f, 44f)
                lineTo(550f, 214f)
                lineTo(490f, 214f)
                close()
                moveTo(781f, 744f)
                lineTo(655f, 619f)
                lineTo(698f, 576f)
                lineTo(824f, 702f)
                lineTo(781f, 744f)
                close()
                moveTo(708f, 295f)
                lineTo(665f, 252f)
                lineTo(771f, 146f)
                lineTo(814f, 189f)
                lineTo(708f, 295f)
                close()
                moveTo(746f, 470f)
                lineTo(746f, 410f)
                lineTo(916f, 410f)
                lineTo(916f, 470f)
                lineTo(746f, 470f)
                close()
                moveTo(212f, 875f)
                lineTo(85f, 748f)
                quadTo(76f, 739f, 76f, 727f)
                quadTo(76f, 715f, 85f, 706f)
                lineTo(455f, 335f)
                quadTo(490f, 300f, 540f, 300f)
                quadTo(590f, 300f, 625f, 335f)
                quadTo(660f, 370f, 660f, 420f)
                quadTo(660f, 470f, 625f, 505f)
                lineTo(254f, 875f)
                quadTo(245f, 884f, 233f, 884f)
                quadTo(221f, 884f, 212f, 875f)
                close()
                moveTo(512f, 533f)
                lineTo(491f, 512f)
                lineTo(470f, 491f)
                lineTo(448.5f, 470f)
                lineTo(427f, 449f)
                lineTo(470f, 491f)
                lineTo(512f, 533f)
                close()
                moveTo(233f, 812f)
                lineTo(512f, 533f)
                lineTo(427f, 449f)
                lineTo(149f, 727f)
                lineTo(233f, 812f)
                close()
            }
        }.build()
        return _WandShine!!
    }

@Suppress("ObjectPropertyName")
private var _WandShine: ImageVector? = null
