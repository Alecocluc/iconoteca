package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EncryptedAdd: ImageVector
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
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 460.5f)
                quadTo(800f, 472f, 798f, 484f)
                quadTo(782f, 479f, 764.52f, 477f)
                quadTo(747.05f, 475f, 730f, 475f)
                quadTo(667f, 475f, 614.5f, 502.5f)
                quadTo(562f, 530f, 527f, 576f)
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
                lineTo(511f, 600f)
                quadTo(494f, 629f, 484.5f, 661.5f)
                quadTo(475f, 694f, 475f, 730f)
                quadTo(475f, 767.61f, 485.5f, 802.8f)
                quadTo(496f, 838f, 516f, 868f)
                quadTo(507f, 871.44f, 498f, 874.19f)
                quadTo(489f, 876.94f, 480f, 879f)
                close()
            }
        }.build()
        return _EncryptedAdd!!
    }

@Suppress("ObjectPropertyName")
private var _EncryptedAdd: ImageVector? = null
