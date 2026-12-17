package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Man2: ImageVector
    get() {
        if (_Man2 != null) {
            return _Man2!!
        }
        _Man2 = ImageVector.Builder(
            name = "Man2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(427.5f, 880f)
                lineTo(427.5f, 600f)
                lineTo(340f, 600f)
                lineTo(340f, 347f)
                quadTo(340f, 322.25f, 357.63f, 304.62f)
                quadTo(375.25f, 287f, 400f, 287f)
                lineTo(560f, 287f)
                quadTo(584.75f, 287f, 602.38f, 304.62f)
                quadTo(620f, 322.25f, 620f, 347f)
                lineTo(620f, 600f)
                lineTo(532.5f, 600f)
                lineTo(532.5f, 880f)
                lineTo(427.5f, 880f)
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
        return _Man2!!
    }

@Suppress("ObjectPropertyName")
private var _Man2: ImageVector? = null
