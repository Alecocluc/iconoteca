package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FlipCameraIos: ImageVector
    get() {
        if (_FlipCameraIos != null) {
            return _FlipCameraIos!!
        }
        _FlipCameraIos = ImageVector.Builder(
            name = "FlipCameraIos",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 727f)
                quadTo(565f, 727f, 621.5f, 665f)
                quadTo(678f, 603f, 683f, 517f)
                lineTo(721f, 555f)
                lineTo(757f, 520f)
                lineTo(657f, 421f)
                lineTo(558f, 520f)
                lineTo(594f, 555f)
                lineTo(634f, 515f)
                quadTo(628f, 581f, 585.5f, 629f)
                quadTo(543f, 677f, 480f, 677f)
                quadTo(466f, 677f, 452.5f, 675f)
                quadTo(439f, 673f, 427f, 667f)
                lineTo(390f, 703f)
                quadTo(410f, 715f, 433f, 721f)
                quadTo(456f, 727f, 480f, 727f)
                close()
                moveTo(305f, 626f)
                lineTo(404f, 527f)
                lineTo(368f, 492f)
                lineTo(328f, 532f)
                quadTo(334f, 466f, 376.5f, 418f)
                quadTo(419f, 370f, 482f, 370f)
                quadTo(496f, 370f, 509.5f, 372f)
                quadTo(523f, 374f, 535f, 380f)
                lineTo(572f, 344f)
                quadTo(552f, 332f, 529f, 326f)
                quadTo(506f, 320f, 482f, 320f)
                quadTo(397f, 320f, 340.5f, 382f)
                quadTo(284f, 444f, 279f, 530f)
                lineTo(241f, 492f)
                lineTo(205f, 527f)
                lineTo(305f, 626f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 244f, 98f, 225.5f)
                quadTo(116f, 207f, 140f, 207f)
                lineTo(287f, 207f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(673f, 207f)
                lineTo(820f, 207f)
                quadTo(843f, 207f, 861.5f, 225.5f)
                quadTo(880f, 244f, 880f, 267f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 861.5f, 822f)
                quadTo(843f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 267f)
                lineTo(645f, 267f)
                lineTo(572f, 180f)
                lineTo(388f, 180f)
                lineTo(315f, 267f)
                lineTo(140f, 267f)
                lineTo(140f, 780f)
                close()
                moveTo(480f, 523f)
                close()
            }
        }.build()
        return _FlipCameraIos!!
    }

@Suppress("ObjectPropertyName")
private var _FlipCameraIos: ImageVector? = null
