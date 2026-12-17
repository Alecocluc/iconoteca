package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LockOpenCircle: ImageVector
    get() {
        if (_LockOpenCircle != null) {
            return _LockOpenCircle!!
        }
        _LockOpenCircle = ImageVector.Builder(
            name = "LockOpenCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(325f, 630f)
                lineTo(635f, 630f)
                lineTo(635f, 400f)
                lineTo(575f, 400f)
                lineTo(575f, 335f)
                quadTo(575f, 296f, 547f, 268f)
                quadTo(519f, 240f, 480f, 240f)
                quadTo(441f, 240f, 413f, 268f)
                quadTo(385f, 296f, 385f, 335f)
                lineTo(385f, 340f)
                lineTo(435f, 340f)
                lineTo(435f, 335f)
                quadTo(435f, 316f, 448f, 303f)
                quadTo(461f, 290f, 480f, 290f)
                quadTo(499f, 290f, 512f, 303f)
                quadTo(525f, 316f, 525f, 335f)
                lineTo(525f, 400f)
                lineTo(325f, 400f)
                lineTo(325f, 630f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _LockOpenCircle!!
    }

@Suppress("ObjectPropertyName")
private var _LockOpenCircle: ImageVector? = null
