package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MotionPhotosOn: ImageVector
    get() {
        if (_MotionPhotosOn != null) {
            return _MotionPhotosOn!!
        }
        _MotionPhotosOn = ImageVector.Builder(
            name = "MotionPhotosOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 446f, 85.5f, 412.99f)
                quadTo(91f, 379.98f, 102f, 348f)
                quadTo(106f, 337f, 117f, 333.5f)
                quadTo(128f, 330f, 138f, 336.3f)
                quadTo(148.71f, 342.6f, 153.36f, 354.8f)
                quadTo(158f, 367f, 155f, 379f)
                quadTo(149f, 404f, 144.5f, 429.15f)
                quadTo(140f, 454.29f, 140f, 480f)
                quadTo(140f, 622.37f, 239f, 721.19f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721.19f)
                quadTo(820f, 622.37f, 820f, 480f)
                quadTo(820f, 337.62f, 721.19f, 238.81f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(452.43f, 140f, 425.43f, 144f)
                quadTo(398.43f, 148f, 372f, 156f)
                quadTo(360f, 160f, 348f, 155f)
                quadTo(336f, 150f, 331f, 139f)
                quadTo(326f, 128f, 332f, 117f)
                quadTo(338f, 106f, 349f, 102f)
                quadTo(380f, 92f, 412f, 86f)
                quadTo(444f, 80f, 476f, 80f)
                quadTo(559f, 80f, 632.5f, 111.5f)
                quadTo(706f, 143f, 760.95f, 197f)
                quadTo(815.89f, 251f, 847.95f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(177.5f, 246.38f)
                quadTo(163f, 231.76f, 163f, 210.88f)
                quadTo(163f, 190f, 177.62f, 175.5f)
                quadTo(192.24f, 161f, 213.12f, 161f)
                quadTo(234f, 161f, 248.5f, 175.62f)
                quadTo(263f, 190.24f, 263f, 211.12f)
                quadTo(263f, 232f, 248.38f, 246.5f)
                quadTo(233.76f, 261f, 212.88f, 261f)
                quadTo(192f, 261f, 177.5f, 246.38f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _MotionPhotosOn!!
    }

@Suppress("ObjectPropertyName")
private var _MotionPhotosOn: ImageVector? = null
