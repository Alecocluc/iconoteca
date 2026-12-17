package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ActionKey: ImageVector
    get() {
        if (_ActionKey != null) {
            return _ActionKey!!
        }
        _ActionKey = ImageVector.Builder(
            name = "ActionKey",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(666f, 820f)
                quadTo(603f, 820f, 558f, 775f)
                quadTo(513f, 730f, 513f, 667f)
                quadTo(513f, 603f, 558f, 558f)
                quadTo(603f, 513f, 666f, 513f)
                quadTo(730f, 513f, 775f, 558f)
                quadTo(820f, 603f, 820f, 667f)
                quadTo(820f, 690f, 813f, 711.5f)
                quadTo(806f, 733f, 794f, 751f)
                lineTo(892f, 850f)
                quadTo(897f, 855f, 899f, 860f)
                quadTo(901f, 865f, 901f, 871f)
                quadTo(901f, 876f, 899f, 881.5f)
                quadTo(897f, 887f, 892f, 892f)
                quadTo(887f, 897f, 882f, 899f)
                quadTo(877f, 901f, 871f, 901f)
                quadTo(866f, 901f, 860.5f, 899f)
                quadTo(855f, 897f, 850f, 892f)
                lineTo(751f, 794f)
                quadTo(733f, 807f, 711f, 813.5f)
                quadTo(689f, 820f, 666f, 820f)
                close()
                moveTo(212f, 821f)
                quadTo(149f, 821f, 104f, 776f)
                quadTo(59f, 731f, 59f, 668f)
                quadTo(59f, 603f, 104f, 558f)
                quadTo(149f, 513f, 212f, 513f)
                quadTo(277f, 513f, 322f, 558f)
                quadTo(367f, 603f, 367f, 668f)
                quadTo(367f, 731f, 322f, 776f)
                quadTo(277f, 821f, 212f, 821f)
                close()
                moveTo(665f, 761f)
                quadTo(705f, 761f, 732.5f, 733.5f)
                quadTo(760f, 706f, 760f, 668f)
                quadTo(760f, 628f, 732.5f, 600.5f)
                quadTo(705f, 573f, 665f, 573f)
                quadTo(627f, 573f, 599.5f, 600.5f)
                quadTo(572f, 628f, 572f, 668f)
                quadTo(572f, 706f, 599.5f, 733.5f)
                quadTo(627f, 761f, 665f, 761f)
                close()
                moveTo(212f, 368f)
                quadTo(149f, 368f, 104f, 323f)
                quadTo(59f, 278f, 59f, 215f)
                quadTo(59f, 150f, 104f, 105f)
                quadTo(149f, 60f, 212f, 60f)
                quadTo(277f, 60f, 322f, 105f)
                quadTo(367f, 150f, 367f, 215f)
                quadTo(367f, 278f, 322f, 323f)
                quadTo(277f, 368f, 212f, 368f)
                close()
                moveTo(665f, 368f)
                quadTo(602f, 368f, 557f, 323f)
                quadTo(512f, 278f, 512f, 215f)
                quadTo(512f, 150f, 557f, 105f)
                quadTo(602f, 60f, 665f, 60f)
                quadTo(730f, 60f, 775f, 105f)
                quadTo(820f, 150f, 820f, 215f)
                quadTo(820f, 278f, 775f, 323f)
                quadTo(730f, 368f, 665f, 368f)
                close()
            }
        }.build()
        return _ActionKey!!
    }

@Suppress("ObjectPropertyName")
private var _ActionKey: ImageVector? = null
