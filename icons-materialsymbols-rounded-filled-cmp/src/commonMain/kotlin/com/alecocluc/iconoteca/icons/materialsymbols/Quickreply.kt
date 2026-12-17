package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Quickreply: ImageVector
    get() {
        if (_Quickreply != null) {
            return _Quickreply!!
        }
        _Quickreply = ImageVector.Builder(
            name = "Quickreply",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(766f, 720f)
                lineTo(736f, 720f)
                quadTo(723f, 720f, 714.5f, 711.5f)
                quadTo(706f, 703f, 706f, 690f)
                lineTo(706f, 510f)
                quadTo(706f, 497f, 714.5f, 488.5f)
                quadTo(723f, 480f, 736f, 480f)
                lineTo(820f, 480f)
                quadTo(831f, 480f, 838f, 489.5f)
                quadTo(845f, 499f, 841f, 510f)
                lineTo(793f, 650f)
                lineTo(846f, 650f)
                quadTo(858f, 650f, 865f, 660f)
                quadTo(872f, 670f, 867f, 681f)
                lineTo(780f, 886f)
                quadTo(778f, 892f, 772f, 890.5f)
                quadTo(766f, 889f, 766f, 883f)
                lineTo(766f, 720f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.5f)
                quadTo(80f, 828f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 390f)
                quadTo(880f, 403f, 871.5f, 411.5f)
                quadTo(863f, 420f, 850f, 420f)
                lineTo(706f, 420f)
                quadTo(681f, 420f, 663.5f, 437.5f)
                quadTo(646f, 455f, 646f, 480f)
                lineTo(646f, 690f)
                quadTo(646f, 703f, 637.5f, 711.5f)
                quadTo(629f, 720f, 616f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _Quickreply!!
    }

@Suppress("ObjectPropertyName")
private var _Quickreply: ImageVector? = null
