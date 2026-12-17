package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Approval: ImageVector
    get() {
        if (_Approval != null) {
            return _Approval!!
        }
        _Approval = ImageVector.Builder(
            name = "Approval",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 620f)
                quadTo(160f, 596f, 178f, 578f)
                quadTo(196f, 560f, 220f, 560f)
                lineTo(740f, 560f)
                quadTo(764f, 560f, 782f, 578f)
                quadTo(800f, 596f, 800f, 620f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 720f)
                lineTo(740f, 720f)
                lineTo(740f, 620f)
                lineTo(220f, 620f)
                lineTo(220f, 720f)
                close()
                moveTo(480f, 560f)
                lineTo(281f, 280f)
                quadTo(281f, 197f, 339.21f, 138.5f)
                quadTo(397.42f, 80f, 480f, 80f)
                quadTo(562.58f, 80f, 620.79f, 138.5f)
                quadTo(679f, 197f, 679f, 280f)
                lineTo(480f, 560f)
                close()
            }
        }.build()
        return _Approval!!
    }

@Suppress("ObjectPropertyName")
private var _Approval: ImageVector? = null
