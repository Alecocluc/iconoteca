package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DiceTwo: ImageVector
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
                moveTo(192f, 34f)
                horizontalLineTo(64f)
                arcTo(30f, 30f, 0f, false, false, 34f, 64f)
                verticalLineTo(192f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, 30f)
                horizontalLineTo(192f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, -30f)
                verticalLineTo(64f)
                arcTo(30f, 30f, 0f, false, false, 192f, 34f)
                close()
                moveToRelative(18f, 158f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, 18f)
                horizontalLineTo(64f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, -18f)
                verticalLineTo(64f)
                arcTo(18f, 18f, 0f, false, true, 64f, 46f)
                horizontalLineTo(192f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                close()
                moveToRelative(-92f, -84f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 118f, 108f)
                close()
                moveToRelative(40f, 40f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 158f, 148f)
                close()
            }
        }.build()
        return _DiceTwo!!
    }

@Suppress("ObjectPropertyName")
private var _DiceTwo: ImageVector? = null
