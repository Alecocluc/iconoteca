package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DiceTwo: ImageVector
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
                moveTo(192f, 36f)
                horizontalLineTo(64f)
                arcTo(28f, 28f, 0f, false, false, 36f, 64f)
                verticalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(64f)
                arcTo(28f, 28f, 0f, false, false, 192f, 36f)
                close()
                moveToRelative(20f, 156f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 64f, 44f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                close()
                moveToRelative(-96f, -84f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 116f, 108f)
                close()
                moveToRelative(40f, 40f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 156f, 148f)
                close()
            }
        }.build()
        return _DiceTwo!!
    }

@Suppress("ObjectPropertyName")
private var _DiceTwo: ImageVector? = null
