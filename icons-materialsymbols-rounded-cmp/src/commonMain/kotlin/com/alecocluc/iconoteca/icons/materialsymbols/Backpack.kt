package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Backpack: ImageVector
    get() {
        if (_Backpack != null) {
            return _Backpack!!
        }
        _Backpack = ImageVector.Builder(
            name = "Backpack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(195.25f, 880f, 177.63f, 862.37f)
                quadTo(160f, 844.75f, 160f, 820f)
                lineTo(160f, 310f)
                quadTo(160f, 255f, 194f, 214.5f)
                quadTo(228f, 174f, 280f, 164f)
                lineTo(280f, 110f)
                quadTo(280f, 97.25f, 288.63f, 88.62f)
                quadTo(297.25f, 80f, 310f, 80f)
                lineTo(350f, 80f)
                quadTo(362.75f, 80f, 371.38f, 88.62f)
                quadTo(380f, 97.25f, 380f, 110f)
                lineTo(380f, 160f)
                lineTo(580f, 160f)
                lineTo(580f, 110f)
                quadTo(580f, 97.25f, 588.63f, 88.62f)
                quadTo(597.25f, 80f, 610f, 80f)
                lineTo(650f, 80f)
                quadTo(662.75f, 80f, 671.38f, 88.62f)
                quadTo(680f, 97.25f, 680f, 110f)
                lineTo(680f, 164f)
                quadTo(732f, 174f, 766f, 214.5f)
                quadTo(800f, 255f, 800f, 310f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 310f)
                quadTo(740f, 272f, 714f, 246f)
                quadTo(688f, 220f, 650f, 220f)
                lineTo(310f, 220f)
                quadTo(272.88f, 220f, 246.44f, 246f)
                quadTo(220f, 272f, 220f, 310f)
                lineTo(220f, 820f)
                close()
                moveTo(620f, 550f)
                lineTo(620f, 600f)
                quadTo(620f, 612.75f, 628.68f, 621.37f)
                quadTo(637.35f, 630f, 650.18f, 630f)
                quadTo(663f, 630f, 671.5f, 621.37f)
                quadTo(680f, 612.75f, 680f, 600f)
                lineTo(680f, 520f)
                quadTo(680f, 507.25f, 671.38f, 498.62f)
                quadTo(662.75f, 490f, 650f, 490f)
                lineTo(310f, 490f)
                quadTo(297.25f, 490f, 288.63f, 498.68f)
                quadTo(280f, 507.35f, 280f, 520.18f)
                quadTo(280f, 533f, 288.63f, 541.5f)
                quadTo(297.25f, 550f, 310f, 550f)
                lineTo(620f, 550f)
                close()
                moveTo(480f, 520f)
                close()
            }
        }.build()
        return _Backpack!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack: ImageVector? = null
