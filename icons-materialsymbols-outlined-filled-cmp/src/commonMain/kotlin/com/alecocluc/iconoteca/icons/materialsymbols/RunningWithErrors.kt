package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RunningWithErrors: ImageVector
    get() {
        if (_RunningWithErrors != null) {
            return _RunningWithErrors!!
        }
        _RunningWithErrors = ImageVector.Builder(
            name = "RunningWithErrors",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(478f, 880f)
                quadTo(395f, 880f, 322f, 848.5f)
                quadTo(249f, 817f, 195f, 763f)
                quadTo(141f, 709f, 109.5f, 636f)
                quadTo(78f, 563f, 78f, 480f)
                quadTo(78f, 397f, 109.5f, 324f)
                quadTo(141f, 251f, 195f, 197f)
                quadTo(249f, 143f, 322f, 111.5f)
                quadTo(395f, 80f, 478f, 80f)
                quadTo(566f, 80f, 644.5f, 116f)
                quadTo(723f, 152f, 780f, 218f)
                lineTo(478f, 520f)
                lineTo(478f, 140f)
                quadTo(336f, 140f, 237f, 239f)
                quadTo(138f, 338f, 138f, 480f)
                quadTo(138f, 622f, 236.81f, 721f)
                quadTo(335.63f, 820f, 478f, 820f)
                quadTo(559f, 820f, 631.5f, 783.5f)
                quadTo(704f, 747f, 757f, 684f)
                lineTo(757f, 767f)
                quadTo(700f, 821f, 628f, 850.5f)
                quadTo(556f, 880f, 478f, 880f)
                close()
                moveTo(817f, 733f)
                lineTo(817f, 406f)
                lineTo(877f, 406f)
                lineTo(877f, 733f)
                lineTo(817f, 733f)
                close()
                moveTo(826.5f, 863.52f)
                quadTo(817f, 854.04f, 817f, 840.02f)
                quadTo(817f, 826f, 826.48f, 816.5f)
                quadTo(835.96f, 807f, 849.98f, 807f)
                quadTo(864f, 807f, 873.5f, 816.48f)
                quadTo(883f, 825.96f, 883f, 839.98f)
                quadTo(883f, 854f, 873.52f, 863.5f)
                quadTo(864.04f, 873f, 850.02f, 873f)
                quadTo(836f, 873f, 826.5f, 863.52f)
                close()
            }
        }.build()
        return _RunningWithErrors!!
    }

@Suppress("ObjectPropertyName")
private var _RunningWithErrors: ImageVector? = null
