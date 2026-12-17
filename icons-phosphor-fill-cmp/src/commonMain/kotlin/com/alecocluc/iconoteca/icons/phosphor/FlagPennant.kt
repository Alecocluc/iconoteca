package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FlagPennant: ImageVector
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
                moveTo(248f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, -5.37f, 7.56f)
                lineTo(64f, 173.69f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 10.63f, -7.56f)
                lineToRelative(184f, 64f)
                arcTo(8f, 8f, 0f, false, true, 248f, 104f)
                close()
            }
        }.build()
        return _FlagPennant!!
    }

@Suppress("ObjectPropertyName")
private var _FlagPennant: ImageVector? = null
