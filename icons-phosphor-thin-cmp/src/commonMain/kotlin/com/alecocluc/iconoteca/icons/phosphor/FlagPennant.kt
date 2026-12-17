package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FlagPennant: ImageVector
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
                moveTo(241.31f, 100.22f)
                lineToRelative(-184f, -64f)
                arcTo(4f, 4f, 0f, false, false, 52f, 40f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(170.84f)
                lineToRelative(181.31f, -63.06f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -7.56f)
                close()
                moveTo(60f, 162.37f)
                verticalLineTo(45.63f)
                lineTo(227.82f, 104f)
                close()
            }
        }.build()
        return _FlagPennant!!
    }

@Suppress("ObjectPropertyName")
private var _FlagPennant: ImageVector? = null
