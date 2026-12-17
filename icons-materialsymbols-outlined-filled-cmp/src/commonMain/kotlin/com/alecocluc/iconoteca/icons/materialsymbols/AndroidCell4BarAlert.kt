package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AndroidCell4BarAlert: ImageVector
    get() {
        if (_AndroidCell4BarAlert != null) {
            return _AndroidCell4BarAlert!!
        }
        _AndroidCell4BarAlert = ImageVector.Builder(
            name = "AndroidCell4BarAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60f, 800f)
                lineTo(60f, 492f)
                lineTo(160f, 492f)
                lineTo(160f, 800f)
                lineTo(60f, 800f)
                close()
                moveTo(307f, 800f)
                lineTo(307f, 389f)
                lineTo(407f, 389f)
                lineTo(407f, 800f)
                lineTo(307f, 800f)
                close()
                moveTo(553f, 800f)
                lineTo(553f, 285f)
                lineTo(653f, 285f)
                lineTo(653f, 800f)
                lineTo(553f, 800f)
                close()
                moveTo(800f, 452f)
                lineTo(800f, 161f)
                lineTo(900f, 161f)
                lineTo(900f, 442f)
                quadTo(892.5f, 441f, 885.38f, 440.5f)
                quadTo(878.25f, 440f, 870f, 440f)
                quadTo(851f, 440f, 834f, 443f)
                quadTo(817f, 446f, 800f, 452f)
                close()
                moveTo(848.5f, 791.32f)
                quadTo(840f, 782.65f, 840f, 769.82f)
                quadTo(840f, 757f, 848.68f, 748.5f)
                quadTo(857.35f, 740f, 870.18f, 740f)
                quadTo(883f, 740f, 891.5f, 748.68f)
                quadTo(900f, 757.35f, 900f, 770.18f)
                quadTo(900f, 783f, 891.32f, 791.5f)
                quadTo(882.65f, 800f, 869.82f, 800f)
                quadTo(857f, 800f, 848.5f, 791.32f)
                close()
                moveTo(840f, 680f)
                lineTo(840f, 500f)
                lineTo(900f, 500f)
                lineTo(900f, 680f)
                lineTo(840f, 680f)
                close()
            }
        }.build()
        return _AndroidCell4BarAlert!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidCell4BarAlert: ImageVector? = null
