package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WorkspacePremium: ImageVector
    get() {
        if (_WorkspacePremium != null) {
            return _WorkspacePremium!!
        }
        _WorkspacePremium = ImageVector.Builder(
            name = "WorkspacePremium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(385f, 548f)
                lineTo(421f, 433f)
                lineTo(326f, 359f)
                lineTo(442f, 359f)
                lineTo(480f, 240f)
                lineTo(517f, 359f)
                lineTo(634f, 359f)
                lineTo(539f, 433f)
                lineTo(574f, 548f)
                lineTo(480f, 477f)
                lineTo(385f, 548f)
                close()
                moveTo(244f, 920f)
                lineTo(244f, 616f)
                quadTo(199f, 569f, 179.5f, 513f)
                quadTo(160f, 457f, 160f, 400f)
                quadTo(160f, 264f, 252f, 172f)
                quadTo(344f, 80f, 480f, 80f)
                quadTo(616f, 80f, 708f, 172f)
                quadTo(800f, 264f, 800f, 400f)
                quadTo(800f, 457f, 780.5f, 513f)
                quadTo(761f, 569f, 716f, 616f)
                lineTo(716f, 920f)
                lineTo(480f, 841f)
                lineTo(244f, 920f)
                close()
                moveTo(664.5f, 584.5f)
                quadTo(740f, 509f, 740f, 400f)
                quadTo(740f, 291f, 664.5f, 215.5f)
                quadTo(589f, 140f, 480f, 140f)
                quadTo(371f, 140f, 295.5f, 215.5f)
                quadTo(220f, 291f, 220f, 400f)
                quadTo(220f, 509f, 295.5f, 584.5f)
                quadTo(371f, 660f, 480f, 660f)
                quadTo(589f, 660f, 664.5f, 584.5f)
                close()
                moveTo(304f, 836f)
                lineTo(480f, 781f)
                lineTo(656f, 836f)
                lineTo(656f, 665f)
                quadTo(616f, 694f, 570f, 707f)
                quadTo(524f, 720f, 480f, 720f)
                quadTo(436f, 720f, 390f, 707f)
                quadTo(344f, 694f, 304f, 665f)
                lineTo(304f, 836f)
                close()
                moveTo(480f, 750f)
                close()
            }
        }.build()
        return _WorkspacePremium!!
    }

@Suppress("ObjectPropertyName")
private var _WorkspacePremium: ImageVector? = null
