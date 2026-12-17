package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LightbulbCircle: ImageVector
    get() {
        if (_LightbulbCircle != null) {
            return _LightbulbCircle!!
        }
        _LightbulbCircle = ImageVector.Builder(
            name = "LightbulbCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 748.5f)
                quadTo(526f, 737f, 529f, 720f)
                lineTo(431f, 720f)
                quadTo(435f, 737f, 448.5f, 748.5f)
                quadTo(462f, 760f, 480f, 760f)
                quadTo(498f, 760f, 512f, 748.5f)
                close()
                moveTo(380f, 650f)
                lineTo(580f, 650f)
                quadTo(588f, 650f, 594f, 644f)
                quadTo(600f, 638f, 600f, 630f)
                quadTo(600f, 622f, 594f, 616f)
                quadTo(588f, 610f, 580f, 610f)
                lineTo(380f, 610f)
                quadTo(372f, 610f, 366f, 616f)
                quadTo(360f, 622f, 360f, 630f)
                quadTo(360f, 638f, 366f, 644f)
                quadTo(372f, 650f, 380f, 650f)
                close()
                moveTo(361f, 560f)
                lineTo(599f, 560f)
                quadTo(636f, 533f, 658f, 491.5f)
                quadTo(680f, 450f, 680f, 400f)
                quadTo(680f, 317f, 621.5f, 258.5f)
                quadTo(563f, 200f, 480f, 200f)
                quadTo(397f, 200f, 338.5f, 258.5f)
                quadTo(280f, 317f, 280f, 400f)
                quadTo(280f, 450f, 302f, 491.5f)
                quadTo(324f, 533f, 361f, 560f)
                close()
                moveTo(375f, 520f)
                quadTo(349f, 495f, 334.5f, 463.5f)
                quadTo(320f, 432f, 320f, 400f)
                quadTo(320f, 334f, 367f, 287f)
                quadTo(414f, 240f, 480f, 240f)
                quadTo(546f, 240f, 593f, 287f)
                quadTo(640f, 334f, 640f, 400f)
                quadTo(640f, 432f, 625.5f, 463.5f)
                quadTo(611f, 495f, 585f, 520f)
                lineTo(375f, 520f)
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
        return _LightbulbCircle!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCircle: ImageVector? = null
