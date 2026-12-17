package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.StarFour: ImageVector
    get() {
        if (_StarFour != null) {
            return _StarFour!!
        }
        _StarFour = ImageVector.Builder(
            name = "StarFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 128f)
                arcToRelative(15.79f, 15.79f, 0f, false, true, -10.5f, 15f)
                lineToRelative(-63.44f, 23.07f)
                lineTo(143f, 229.5f)
                arcToRelative(16f, 16f, 0f, false, true, -30f, 0f)
                lineTo(89.93f, 166f)
                lineTo(26.5f, 143f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -30f)
                lineTo(90f, 89.93f)
                lineTo(113f, 26.5f)
                arcToRelative(16f, 16f, 0f, false, true, 30f, 0f)
                lineTo(166.07f, 90f)
                lineTo(229.5f, 113f)
                arcTo(15.79f, 15.79f, 0f, false, true, 240f, 128f)
                close()
            }
        }.build()
        return _StarFour!!
    }

@Suppress("ObjectPropertyName")
private var _StarFour: ImageVector? = null
