package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Schedule: ImageVector
    get() {
        if (_Schedule != null) {
            return _Schedule!!
        }
        _Schedule = ImageVector.Builder(
            name = "Schedule",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(513f, 468f)
                lineTo(513f, 297f)
                quadTo(513f, 284f, 504.5f, 275.5f)
                quadTo(496f, 267f, 483f, 267f)
                quadTo(470f, 267f, 461.5f, 275.5f)
                quadTo(453f, 284f, 453f, 297f)
                lineTo(453f, 480f)
                quadTo(453f, 486f, 455f, 491f)
                quadTo(457f, 496f, 461f, 501f)
                lineTo(605f, 650f)
                quadTo(614f, 660f, 627.5f, 659.5f)
                quadTo(641f, 659f, 650f, 650f)
                quadTo(659f, 641f, 659f, 628f)
                quadTo(659f, 615f, 650f, 606f)
                lineTo(513f, 468f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 398f, 111.5f, 325f)
                quadTo(143f, 252f, 197.5f, 197.5f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(562f, 80f, 635f, 111.5f)
                quadTo(708f, 143f, 762.5f, 197.5f)
                quadTo(817f, 252f, 848.5f, 325f)
                quadTo(880f, 398f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 762.5f, 762.5f)
                quadTo(708f, 817f, 635f, 848.5f)
                quadTo(562f, 880f, 480f, 880f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(480f, 820f)
                quadTo(620f, 820f, 720f, 720f)
                quadTo(820f, 620f, 820f, 480f)
                quadTo(820f, 340f, 720f, 240f)
                quadTo(620f, 140f, 480f, 140f)
                quadTo(340f, 140f, 240f, 240f)
                quadTo(140f, 340f, 140f, 480f)
                quadTo(140f, 620f, 240f, 720f)
                quadTo(340f, 820f, 480f, 820f)
                close()
            }
        }.build()
        return _Schedule!!
    }

@Suppress("ObjectPropertyName")
private var _Schedule: ImageVector? = null
