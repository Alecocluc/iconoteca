package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TouchpadMouse: ImageVector
    get() {
        if (_TouchpadMouse != null) {
            return _TouchpadMouse!!
        }
        _TouchpadMouse = ImageVector.Builder(
            name = "TouchpadMouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(773f, 773.14f)
                quadTo(820f, 726.29f, 820f, 660f)
                lineTo(820f, 590f)
                lineTo(500f, 590f)
                lineTo(500f, 660f)
                quadTo(500f, 726.29f, 546.8f, 773.14f)
                quadTo(593.6f, 820f, 659.8f, 820f)
                quadTo(726f, 820f, 773f, 773.14f)
                close()
                moveTo(500f, 530f)
                lineTo(630f, 530f)
                lineTo(630f, 383f)
                quadTo(576f, 394f, 540f, 434.5f)
                quadTo(504f, 475f, 500f, 530f)
                close()
                moveTo(690f, 530f)
                lineTo(820f, 530f)
                quadTo(816f, 475f, 780f, 434.5f)
                quadTo(744f, 394f, 690f, 383f)
                lineTo(690f, 530f)
                close()
                moveTo(504f, 816f)
                quadTo(440f, 752f, 440f, 660f)
                lineTo(440f, 540f)
                quadTo(440f, 448f, 504f, 384f)
                quadTo(568f, 320f, 660f, 320f)
                quadTo(752f, 320f, 816f, 384f)
                quadTo(880f, 448f, 880f, 540f)
                lineTo(880f, 660f)
                quadTo(880f, 752f, 816f, 816f)
                quadTo(752f, 880f, 660f, 880f)
                quadTo(568f, 880f, 504f, 816f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(850f, 160f)
                quadTo(862.75f, 160f, 871.38f, 168.68f)
                quadTo(880f, 177.35f, 880f, 190.18f)
                quadTo(880f, 203f, 871.38f, 211.5f)
                quadTo(862.75f, 220f, 850f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(350f, 740f)
                quadTo(362.75f, 740f, 371.38f, 748.68f)
                quadTo(380f, 757.35f, 380f, 770.18f)
                quadTo(380f, 783f, 371.38f, 791.5f)
                quadTo(362.75f, 800f, 350f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _TouchpadMouse!!
    }

@Suppress("ObjectPropertyName")
private var _TouchpadMouse: ImageVector? = null
