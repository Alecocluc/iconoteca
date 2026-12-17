package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BottomRightClick: ImageVector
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
                moveTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.32f)
                quadTo(120f, 822.65f, 120f, 809.82f)
                quadTo(120f, 797f, 128.63f, 788.5f)
                quadTo(137.25f, 780f, 150f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 150f)
                quadTo(780f, 137.25f, 788.68f, 128.62f)
                quadTo(797.35f, 120f, 810.18f, 120f)
                quadTo(823f, 120f, 831.5f, 128.62f)
                quadTo(840f, 137.25f, 840f, 150f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(150f, 840f)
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
                moveTo(250f, 480f)
                quadTo(237.25f, 480f, 228.63f, 471.32f)
                quadTo(220f, 462.65f, 220f, 449.82f)
                quadTo(220f, 437f, 228.63f, 428.5f)
                quadTo(237.25f, 420f, 250f, 420f)
                lineTo(378f, 420f)
                lineTo(140f, 182f)
                quadTo(131f, 173.2f, 131f, 161.1f)
                quadTo(131f, 149f, 140.05f, 140f)
                quadTo(149.11f, 131f, 161.55f, 131f)
                quadTo(174f, 131f, 183f, 140f)
                lineTo(420f, 378f)
                lineTo(420f, 250f)
                quadTo(420f, 237.25f, 428.68f, 228.62f)
                quadTo(437.35f, 220f, 450.18f, 220f)
                quadTo(463f, 220f, 471.5f, 228.62f)
                quadTo(480f, 237.25f, 480f, 250f)
                lineTo(480f, 450f)
                quadTo(480f, 462.75f, 471.38f, 471.37f)
                quadTo(462.75f, 480f, 450f, 480f)
                lineTo(250f, 480f)
                close()
            }
        }.build()
        return _BottomRightClick!!
    }

@Suppress("ObjectPropertyName")
private var _BottomRightClick: ImageVector? = null
