package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Mouse: ImageVector
    get() {
        if (_Mouse != null) {
            return _Mouse!!
        }
        _Mouse = ImageVector.Builder(
            name = "Mouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(362f, 880f, 281f, 799f)
                quadTo(200f, 718f, 200f, 600f)
                lineTo(200f, 340f)
                quadTo(200f, 222f, 281f, 141f)
                quadTo(362f, 60f, 480f, 60f)
                quadTo(598f, 60f, 679f, 141f)
                quadTo(760f, 222f, 760f, 340f)
                lineTo(760f, 600f)
                quadTo(760f, 718f, 679f, 799f)
                quadTo(598f, 880f, 480f, 880f)
                close()
                moveTo(510f, 340f)
                lineTo(700f, 340f)
                quadTo(700f, 259f, 647f, 196f)
                quadTo(594f, 133f, 510f, 122f)
                lineTo(510f, 340f)
                close()
                moveTo(260f, 340f)
                lineTo(450f, 340f)
                lineTo(450f, 122f)
                quadTo(366f, 133f, 313f, 196f)
                quadTo(260f, 259f, 260f, 340f)
                close()
                moveTo(479.79f, 820f)
                quadTo(571f, 820f, 635.5f, 755.65f)
                quadTo(700f, 691.3f, 700f, 600f)
                lineTo(700f, 400f)
                lineTo(260f, 400f)
                lineTo(260f, 600f)
                quadTo(260f, 691.3f, 324.29f, 755.65f)
                quadTo(388.58f, 820f, 479.79f, 820f)
                close()
                moveTo(480f, 400f)
                close()
                moveTo(510f, 340f)
                close()
                moveTo(450f, 340f)
                close()
                moveTo(480f, 400f)
                close()
            }
        }.build()
        return _Mouse!!
    }

@Suppress("ObjectPropertyName")
private var _Mouse: ImageVector? = null
