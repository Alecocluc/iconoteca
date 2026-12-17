package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CreateNewFolder: ImageVector
    get() {
        if (_CreateNewFolder != null) {
            return _CreateNewFolder!!
        }
        _CreateNewFolder = ImageVector.Builder(
            name = "CreateNewFolder",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(396f, 160f)
                quadTo(408.44f, 160f, 419.72f, 165f)
                quadTo(431f, 170f, 439.09f, 178.09f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 740f)
                quadTo(880f, 763f, 861.5f, 781.5f)
                quadTo(843f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(550f, 550f)
                lineTo(550f, 610f)
                quadTo(550f, 622.75f, 558.68f, 631.37f)
                quadTo(567.35f, 640f, 580.18f, 640f)
                quadTo(593f, 640f, 601.5f, 631.37f)
                quadTo(610f, 622.75f, 610f, 610f)
                lineTo(610f, 550f)
                lineTo(670f, 550f)
                quadTo(682.75f, 550f, 691.38f, 541.32f)
                quadTo(700f, 532.65f, 700f, 519.82f)
                quadTo(700f, 507f, 691.38f, 498.5f)
                quadTo(682.75f, 490f, 670f, 490f)
                lineTo(610f, 490f)
                lineTo(610f, 430f)
                quadTo(610f, 417.25f, 601.32f, 408.62f)
                quadTo(592.65f, 400f, 579.82f, 400f)
                quadTo(567f, 400f, 558.5f, 408.62f)
                quadTo(550f, 417.25f, 550f, 430f)
                lineTo(550f, 490f)
                lineTo(490f, 490f)
                quadTo(477.25f, 490f, 468.63f, 498.68f)
                quadTo(460f, 507.35f, 460f, 520.18f)
                quadTo(460f, 533f, 468.63f, 541.5f)
                quadTo(477.25f, 550f, 490f, 550f)
                lineTo(550f, 550f)
                close()
            }
        }.build()
        return _CreateNewFolder!!
    }

@Suppress("ObjectPropertyName")
private var _CreateNewFolder: ImageVector? = null
