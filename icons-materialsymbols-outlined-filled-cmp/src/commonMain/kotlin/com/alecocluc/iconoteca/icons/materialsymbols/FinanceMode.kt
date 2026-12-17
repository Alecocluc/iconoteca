package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FinanceMode: ImageVector
    get() {
        if (_FinanceMode != null) {
            return _FinanceMode!!
        }
        _FinanceMode = ImageVector.Builder(
            name = "FinanceMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(318f, 540f)
                lineTo(318f, 245f)
                lineTo(408f, 245f)
                lineTo(408f, 540f)
                lineTo(363f, 495f)
                lineTo(318f, 540f)
                close()
                moveTo(512f, 631f)
                lineTo(512f, 80f)
                lineTo(602f, 80f)
                lineTo(602f, 541f)
                lineTo(512f, 631f)
                close()
                moveTo(124f, 731f)
                lineTo(124f, 411f)
                lineTo(214f, 411f)
                lineTo(214f, 641f)
                lineTo(124f, 731f)
                close()
                moveTo(120f, 842f)
                lineTo(366f, 596f)
                lineTo(515f, 728f)
                lineTo(777f, 466f)
                lineTo(689f, 466f)
                lineTo(689f, 406f)
                lineTo(880f, 406f)
                lineTo(880f, 596f)
                lineTo(820f, 596f)
                lineTo(820f, 508f)
                lineTo(517f, 811f)
                lineTo(368f, 680f)
                lineTo(206f, 842f)
                lineTo(120f, 842f)
                close()
            }
        }.build()
        return _FinanceMode!!
    }

@Suppress("ObjectPropertyName")
private var _FinanceMode: ImageVector? = null
