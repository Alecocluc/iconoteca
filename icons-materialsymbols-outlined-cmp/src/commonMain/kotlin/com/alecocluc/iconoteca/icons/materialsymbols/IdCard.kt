package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.IdCard: ImageVector
    get() {
        if (_IdCard != null) {
            return _IdCard!!
        }
        _IdCard = ImageVector.Builder(
            name = "IdCard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(580f, 510f)
                lineTo(760f, 510f)
                lineTo(760f, 450f)
                lineTo(580f, 450f)
                lineTo(580f, 510f)
                close()
                moveTo(580f, 390f)
                lineTo(760f, 390f)
                lineTo(760f, 330f)
                lineTo(580f, 330f)
                lineTo(580f, 390f)
                close()
                moveTo(200f, 640f)
                lineTo(520f, 640f)
                lineTo(520f, 621f)
                quadTo(520f, 579f, 477.5f, 552.5f)
                quadTo(435f, 526f, 360f, 526f)
                quadTo(285f, 526f, 242.5f, 552.5f)
                quadTo(200f, 579f, 200f, 621f)
                lineTo(200f, 640f)
                close()
                moveTo(411.5f, 444.58f)
                quadTo(433f, 423.16f, 433f, 393.08f)
                quadTo(433f, 363f, 411.58f, 341.5f)
                quadTo(390.16f, 320f, 360.08f, 320f)
                quadTo(330f, 320f, 308.5f, 341.42f)
                quadTo(287f, 362.84f, 287f, 392.92f)
                quadTo(287f, 423f, 308.42f, 444.5f)
                quadTo(329.84f, 466f, 359.92f, 466f)
                quadTo(390f, 466f, 411.5f, 444.58f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _IdCard!!
    }

@Suppress("ObjectPropertyName")
private var _IdCard: ImageVector? = null
