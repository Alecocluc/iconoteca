package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Encrypted: ImageVector
    get() {
        if (_Encrypted != null) {
            return _Encrypted!!
        }
        _Encrypted = ImageVector.Builder(
            name = "Encrypted",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 589f, 710f, 716.5f)
                quadTo(620f, 844f, 480f, 879f)
                close()
            }
        }.build()
        return _Encrypted!!
    }

@Suppress("ObjectPropertyName")
private var _Encrypted: ImageVector? = null
