package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameButtonL2: ImageVector
    get() {
        if (_GameButtonL2 != null) {
            return _GameButtonL2!!
        }
        _GameButtonL2 = ImageVector.Builder(
            name = "GameButtonL2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 314f)
                quadTo(80f, 250f, 124.5f, 205f)
                quadTo(169f, 160f, 233f, 160f)
                lineTo(727f, 160f)
                quadTo(791f, 160f, 835.5f, 205f)
                quadTo(880f, 250f, 880f, 314f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 314f)
                quadTo(820f, 275f, 793f, 247.5f)
                quadTo(766f, 220f, 727f, 220f)
                lineTo(233f, 220f)
                quadTo(194f, 220f, 167f, 247.5f)
                quadTo(140f, 275f, 140f, 314f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(140f, 740f)
                close()
                moveTo(485f, 622f)
                lineTo(679f, 622f)
                lineTo(679f, 576f)
                lineTo(545f, 576f)
                lineTo(545f, 574f)
                lineTo(591f, 536f)
                quadTo(633f, 501f, 651f, 472f)
                quadTo(669f, 443f, 669f, 414f)
                quadTo(669f, 378f, 645f, 358f)
                quadTo(621f, 338f, 578f, 338f)
                quadTo(552f, 338f, 530f, 347f)
                quadTo(508f, 356f, 485f, 375f)
                lineTo(511f, 408f)
                quadTo(533f, 391f, 546f, 386f)
                quadTo(559f, 381f, 578f, 381f)
                quadTo(598f, 381f, 608.5f, 390.5f)
                quadTo(619f, 400f, 619f, 417f)
                quadTo(619f, 443f, 602f, 465f)
                quadTo(585f, 487f, 550f, 519f)
                lineTo(485f, 580f)
                lineTo(485f, 622f)
                close()
                moveTo(279f, 622f)
                lineTo(442f, 622f)
                lineTo(442f, 576f)
                lineTo(329f, 576f)
                lineTo(329f, 341f)
                lineTo(279f, 341f)
                lineTo(279f, 622f)
                close()
            }
        }.build()
        return _GameButtonL2!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonL2: ImageVector? = null
