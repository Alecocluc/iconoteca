package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BottomRightClick: ImageVector
    get() {
        if (_BottomRightClick != null) {
            return _BottomRightClick!!
        }
        _BottomRightClick = ImageVector.Builder(
            name = "BottomRightClick",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(550.5f, 649.41f)
                quadTo(530f, 628.82f, 530f, 599.91f)
                quadTo(530f, 571f, 550.59f, 550.5f)
                quadTo(571.18f, 530f, 600.09f, 530f)
                quadTo(629f, 530f, 649.5f, 550.59f)
                quadTo(670f, 571.18f, 670f, 600.09f)
                quadTo(670f, 629f, 649.41f, 649.5f)
                quadTo(628.82f, 670f, 599.91f, 670f)
                quadTo(571f, 670f, 550.5f, 649.41f)
                close()
                moveTo(220f, 480f)
                lineTo(220f, 420f)
                lineTo(378f, 420f)
                lineTo(119f, 161f)
                lineTo(161f, 119f)
                lineTo(420f, 378f)
                lineTo(420f, 220f)
                lineTo(480f, 220f)
                lineTo(480f, 480f)
                lineTo(220f, 480f)
                close()
            }
        }.build()
        return _BottomRightClick!!
    }

@Suppress("ObjectPropertyName")
private var _BottomRightClick: ImageVector? = null
