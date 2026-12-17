package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Man4: ImageVector
    get() {
        if (_Man4 != null) {
            return _Man4!!
        }
        _Man4 = ImageVector.Builder(
            name = "Man4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(416f, 854f)
                lineTo(349f, 355f)
                quadTo(345f, 328f, 363.29f, 307.5f)
                quadTo(381.57f, 287f, 409f, 287f)
                lineTo(551f, 287f)
                quadTo(578.43f, 287f, 596.71f, 307.5f)
                quadTo(615f, 328f, 611f, 355f)
                lineTo(544f, 854f)
                quadTo(542f, 865f, 533.4f, 872.5f)
                quadTo(524.79f, 880f, 513.57f, 880f)
                lineTo(446.22f, 880f)
                quadTo(435f, 880f, 426.5f, 872.5f)
                quadTo(418f, 865f, 416f, 854f)
                close()
                moveTo(480.08f, 226f)
                quadTo(450f, 226f, 428.5f, 204.58f)
                quadTo(407f, 183.16f, 407f, 153.08f)
                quadTo(407f, 123f, 428.42f, 101.5f)
                quadTo(449.84f, 80f, 479.92f, 80f)
                quadTo(510f, 80f, 531.5f, 101.42f)
                quadTo(553f, 122.84f, 553f, 152.92f)
                quadTo(553f, 183f, 531.58f, 204.5f)
                quadTo(510.16f, 226f, 480.08f, 226f)
                close()
            }
        }.build()
        return _Man4!!
    }

@Suppress("ObjectPropertyName")
private var _Man4: ImageVector? = null
