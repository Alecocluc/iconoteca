package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LockOpenCircle: ImageVector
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
                moveTo(370f, 630f)
                lineTo(590f, 630f)
                quadTo(608.75f, 630f, 621.88f, 616.87f)
                quadTo(635f, 603.75f, 635f, 585f)
                lineTo(635f, 445f)
                quadTo(635f, 426.25f, 621.88f, 413.12f)
                quadTo(608.75f, 400f, 590f, 400f)
                lineTo(575f, 400f)
                lineTo(575f, 335f)
                quadTo(575f, 296f, 547f, 268f)
                quadTo(519f, 240f, 480f, 240f)
                quadTo(441f, 240f, 413f, 268f)
                quadTo(385f, 296f, 385f, 335f)
                lineTo(385f, 340f)
                lineTo(435f, 340f)
                lineTo(435f, 335f)
                quadTo(435f, 315.87f, 447.91f, 302.94f)
                quadTo(460.82f, 290f, 479.91f, 290f)
                quadTo(499f, 290f, 512f, 302.94f)
                quadTo(525f, 315.87f, 525f, 335f)
                lineTo(525f, 400f)
                lineTo(370f, 400f)
                quadTo(351.25f, 400f, 338.13f, 413.12f)
                quadTo(325f, 426.25f, 325f, 445f)
                lineTo(325f, 585f)
                quadTo(325f, 603.75f, 338.13f, 616.87f)
                quadTo(351.25f, 630f, 370f, 630f)
                close()
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
                moveTo(480.5f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 479.5f)
                quadTo(820f, 338f, 721.19f, 239f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 238.81f)
                quadTo(140f, 337.62f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480.5f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _LockOpenCircle!!
    }

@Suppress("ObjectPropertyName")
private var _LockOpenCircle: ImageVector? = null
