package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Quickreply: ImageVector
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
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 390f)
                quadTo(880f, 402.75f, 871.32f, 411.37f)
                quadTo(862.65f, 420f, 849.82f, 420f)
                quadTo(837f, 420f, 828.5f, 411.37f)
                quadTo(820f, 402.75f, 820f, 390f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                lineTo(616f, 660f)
                quadTo(628.75f, 660f, 637.38f, 668.68f)
                quadTo(646f, 677.35f, 646f, 690.18f)
                quadTo(646f, 703f, 637.38f, 711.5f)
                quadTo(628.75f, 720f, 616f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(766f, 720f)
                lineTo(735.82f, 720f)
                quadTo(723f, 720f, 714.5f, 711.37f)
                quadTo(706f, 702.75f, 706f, 690f)
                lineTo(706f, 510f)
                quadTo(706f, 497.25f, 714.63f, 488.62f)
                quadTo(723.25f, 480f, 736f, 480f)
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
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _Quickreply!!
    }

@Suppress("ObjectPropertyName")
private var _Quickreply: ImageVector? = null
