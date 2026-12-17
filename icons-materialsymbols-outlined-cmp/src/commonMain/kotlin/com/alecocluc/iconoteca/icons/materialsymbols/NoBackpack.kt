package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NoBackpack: ImageVector
    get() {
        if (_NoBackpack != null) {
            return _NoBackpack!!
        }
        _NoBackpack = ImageVector.Builder(
            name = "NoBackpack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800f, 715f)
                lineTo(740f, 655f)
                lineTo(740f, 310f)
                quadTo(740f, 272f, 714f, 246f)
                quadTo(688f, 220f, 650f, 220f)
                lineTo(305f, 220f)
                lineTo(256f, 171f)
                quadTo(261f, 169f, 267.5f, 167f)
                quadTo(274f, 165f, 280f, 164f)
                lineTo(280f, 80f)
                lineTo(380f, 80f)
                lineTo(380f, 160f)
                lineTo(580f, 160f)
                lineTo(580f, 80f)
                lineTo(680f, 80f)
                lineTo(680f, 164f)
                quadTo(731f, 173f, 765.5f, 213.5f)
                quadTo(800f, 254f, 800f, 310f)
                lineTo(800f, 715f)
                close()
                moveTo(680f, 595f)
                lineTo(575f, 490f)
                lineTo(680f, 490f)
                lineTo(680f, 595f)
                close()
                moveTo(464f, 490f)
                lineTo(464f, 550f)
                lineTo(280f, 550f)
                lineTo(280f, 490f)
                lineTo(464f, 490f)
                close()
                moveTo(529f, 444f)
                close()
                moveTo(476f, 561f)
                close()
                moveTo(204f, 204f)
                lineTo(246f, 246f)
                quadTo(234f, 258f, 227f, 274.39f)
                quadTo(220f, 290.78f, 220f, 310f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 740f)
                lineTo(800f, 800f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                quadTo(195.25f, 880f, 177.63f, 862.37f)
                quadTo(160f, 844.75f, 160f, 820f)
                lineTo(160f, 310f)
                quadTo(160f, 278f, 172f, 251f)
                quadTo(184f, 224f, 204f, 204f)
                close()
                moveTo(813f, 899f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
            }
        }.build()
        return _NoBackpack!!
    }

@Suppress("ObjectPropertyName")
private var _NoBackpack: ImageVector? = null
