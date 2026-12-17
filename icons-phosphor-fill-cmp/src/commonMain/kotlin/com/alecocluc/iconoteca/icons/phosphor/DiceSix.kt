package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DiceSix: ImageVector
    get() {
        if (_DiceSix != null) {
            return _DiceSix!!
        }
        _DiceSix = ImageVector.Builder(
            name = "DiceSix",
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
                moveTo(92f, 184f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 184f)
                close()
                moveToRelative(0f, -44f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 140f)
                close()
                moveToRelative(0f, -44f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 96f)
                close()
                moveToRelative(72f, 88f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 184f)
                close()
                moveToRelative(0f, -44f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 140f)
                close()
                moveToRelative(0f, -44f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 96f)
                close()
            }
        }.build()
        return _DiceSix!!
    }

@Suppress("ObjectPropertyName")
private var _DiceSix: ImageVector? = null
