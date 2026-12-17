package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EncryptedAdd: ImageVector
    get() {
        if (_EncryptedAdd != null) {
            return _EncryptedAdd!!
        }
        _EncryptedAdd = ImageVector.Builder(
            name = "EncryptedAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 458f, 798f, 479f)
                quadTo(796f, 500f, 792f, 521f)
                lineTo(732f, 521f)
                quadTo(737f, 500f, 738.5f, 479f)
                quadTo(740f, 458f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                lineTo(480f, 879f)
                close()
                moveTo(700f, 880f)
                lineTo(700f, 760f)
                lineTo(580f, 760f)
                lineTo(580f, 700f)
                lineTo(700f, 700f)
                lineTo(700f, 580f)
                lineTo(760f, 580f)
                lineTo(760f, 700f)
                lineTo(880f, 700f)
                lineTo(880f, 760f)
                lineTo(760f, 760f)
                lineTo(760f, 880f)
                lineTo(700f, 880f)
                close()
                moveTo(429f, 600f)
                lineTo(531f, 600f)
                lineTo(506f, 455f)
                quadTo(526.47f, 445.85f, 538.23f, 428.45f)
                quadTo(550f, 411.06f, 550f, 390f)
                quadTo(550f, 361.12f, 529.41f, 340.56f)
                quadTo(508.82f, 320f, 479.91f, 320f)
                quadTo(451f, 320f, 430.5f, 340.56f)
                quadTo(410f, 361.12f, 410f, 390f)
                quadTo(410f, 411.06f, 421.77f, 428.45f)
                quadTo(433.53f, 445.85f, 454f, 455f)
                lineTo(429f, 600f)
                close()
            }
        }.build()
        return _EncryptedAdd!!
    }

@Suppress("ObjectPropertyName")
private var _EncryptedAdd: ImageVector? = null
