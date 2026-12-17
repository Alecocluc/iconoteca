package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FlagPennant: ImageVector
    get() {
        if (_FlagPennant != null) {
            return _FlagPennant!!
        }
        _FlagPennant = ImageVector.Builder(
            name = "FlagPennant",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242f, 98.33f)
                lineToRelative(-184f, -64f)
                arcTo(6f, 6f, 0f, false, false, 50f, 40f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(172.27f)
                lineToRelative(180f, -62.6f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -11.34f)
                close()
                moveTo(62f, 159.56f)
                verticalLineTo(48.44f)
                lineTo(221.74f, 104f)
                close()
            }
        }.build()
        return _FlagPennant!!
    }

@Suppress("ObjectPropertyName")
private var _FlagPennant: ImageVector? = null
