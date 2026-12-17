package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Valve: ImageVector
    get() {
        if (_Valve != null) {
            return _Valve!!
        }
        _Valve = ImageVector.Builder(
            name = "Valve",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 340f)
                lineTo(450f, 180f)
                lineTo(290f, 180f)
                lineTo(290f, 120f)
                lineTo(670f, 120f)
                lineTo(670f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 340f)
                lineTo(450f, 340f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 530f)
                lineTo(220f, 530f)
                lineTo(220f, 570f)
                lineTo(370f, 570f)
                lineTo(370f, 430f)
                lineTo(330f, 430f)
                lineTo(330f, 370f)
                lineTo(630f, 370f)
                lineTo(630f, 430f)
                lineTo(590f, 430f)
                lineTo(590f, 570f)
                lineTo(740f, 570f)
                lineTo(740f, 530f)
                lineTo(800f, 530f)
                lineTo(800f, 840f)
                lineTo(740f, 840f)
                lineTo(740f, 800f)
                lineTo(220f, 800f)
                lineTo(220f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 630f)
                lineTo(530f, 630f)
                lineTo(530f, 430f)
                lineTo(430f, 430f)
                lineTo(430f, 630f)
                lineTo(220f, 630f)
                lineTo(220f, 740f)
                close()
                moveTo(480f, 740f)
                close()
            }
        }.build()
        return _Valve!!
    }

@Suppress("ObjectPropertyName")
private var _Valve: ImageVector? = null
