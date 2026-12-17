package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FlagPennant: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 104f)
                lineTo(56f, 168f)
                verticalLineTo(40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242.63f, 96.44f)
                lineToRelative(-184f, -64f)
                arcTo(8f, 8f, 0f, false, false, 48f, 40f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(173.69f)
                lineToRelative(178.63f, -62.13f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -15.12f)
                close()
                moveTo(64f, 156.75f)
                verticalLineTo(51.25f)
                lineTo(215.65f, 104f)
                close()
            }
        }.build()
        return _FlagPennant!!
    }

@Suppress("ObjectPropertyName")
private var _FlagPennant: ImageVector? = null
