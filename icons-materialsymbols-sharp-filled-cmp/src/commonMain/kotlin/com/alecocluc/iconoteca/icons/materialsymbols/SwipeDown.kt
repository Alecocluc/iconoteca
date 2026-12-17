package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SwipeDown: ImageVector
    get() {
        if (_SwipeDown != null) {
            return _SwipeDown!!
        }
        _SwipeDown = ImageVector.Builder(
            name = "SwipeDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170f, 571f)
                lineTo(44f, 445f)
                lineTo(72f, 417f)
                lineTo(146f, 490f)
                quadTo(138f, 458f, 134f, 426f)
                quadTo(130f, 394f, 130f, 362f)
                quadTo(130f, 285f, 154.5f, 213f)
                quadTo(179f, 141f, 226f, 80f)
                lineTo(255f, 109f)
                quadTo(213f, 164f, 191.5f, 228.5f)
                quadTo(170f, 293f, 170f, 362f)
                quadTo(170f, 396f, 176f, 429f)
                quadTo(182f, 462f, 190f, 494f)
                lineTo(268f, 417f)
                lineTo(296f, 445f)
                lineTo(170f, 571f)
                close()
                moveTo(604f, 849f)
                lineTo(295f, 706f)
                lineTo(313f, 638f)
                lineTo(454f, 627f)
                lineTo(327f, 280f)
                lineTo(384f, 258f)
                lineTo(493f, 559f)
                lineTo(556f, 536f)
                lineTo(495f, 367f)
                lineTo(551f, 347f)
                lineTo(612f, 516f)
                lineTo(674f, 493f)
                lineTo(627f, 362f)
                lineTo(683f, 341f)
                lineTo(731f, 473f)
                lineTo(794f, 450f)
                lineTo(773f, 394f)
                lineTo(830f, 372f)
                lineTo(955f, 720f)
                lineTo(604f, 849f)
                close()
            }
        }.build()
        return _SwipeDown!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeDown: ImageVector? = null
