package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DiceTwo: ImageVector
    get() {
        if (_DiceTwo != null) {
            return _DiceTwo!!
        }
        _DiceTwo = ImageVector.Builder(
            name = "DiceTwo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 32f)
                horizontalLineTo(64f)
                arcTo(32f, 32f, 0f, false, false, 32f, 64f)
                verticalLineTo(192f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineTo(192f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(64f)
                arcTo(32f, 32f, 0f, false, false, 192f, 32f)
                close()
                moveToRelative(-84f, 88f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 108f, 120f)
                close()
                moveToRelative(40f, 40f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 148f, 160f)
                close()
            }
        }.build()
        return _DiceTwo!!
    }

@Suppress("ObjectPropertyName")
private var _DiceTwo: ImageVector? = null
