package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AccountTree: ImageVector
    get() {
        if (_AccountTree != null) {
            return _AccountTree!!
        }
        _AccountTree = ImageVector.Builder(
            name = "AccountTree",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(604f, 840f)
                lineTo(604f, 715f)
                lineTo(450f, 715f)
                lineTo(450f, 305f)
                lineTo(357f, 305f)
                lineTo(357f, 435f)
                lineTo(80f, 435f)
                lineTo(80f, 120f)
                lineTo(357f, 120f)
                lineTo(357f, 245f)
                lineTo(604f, 245f)
                lineTo(604f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 435f)
                lineTo(604f, 435f)
                lineTo(604f, 305f)
                lineTo(510f, 305f)
                lineTo(510f, 655f)
                lineTo(604f, 655f)
                lineTo(604f, 525f)
                lineTo(880f, 525f)
                lineTo(880f, 840f)
                lineTo(604f, 840f)
                close()
                moveTo(140f, 180f)
                lineTo(140f, 375f)
                lineTo(140f, 180f)
                close()
                moveTo(664f, 585f)
                lineTo(664f, 780f)
                lineTo(664f, 585f)
                close()
                moveTo(664f, 180f)
                lineTo(664f, 375f)
                lineTo(664f, 180f)
                close()
                moveTo(664f, 375f)
                lineTo(820f, 375f)
                lineTo(820f, 180f)
                lineTo(664f, 180f)
                lineTo(664f, 375f)
                close()
                moveTo(664f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 585f)
                lineTo(664f, 585f)
                lineTo(664f, 780f)
                close()
                moveTo(140f, 375f)
                lineTo(297f, 375f)
                lineTo(297f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 375f)
                close()
            }
        }.build()
        return _AccountTree!!
    }

@Suppress("ObjectPropertyName")
private var _AccountTree: ImageVector? = null
