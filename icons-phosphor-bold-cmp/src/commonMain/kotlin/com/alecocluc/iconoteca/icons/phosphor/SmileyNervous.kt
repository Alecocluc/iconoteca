package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SmileyNervous: ImageVector
    get() {
        if (_SmileyNervous != null) {
            return _SmileyNervous!!
        }
        _SmileyNervous = ImageVector.Builder(
            name = "SmileyNervous",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184.49f, 176.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(160f, 169f)
                lineToRelative(-7.51f, 7.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(128f, 169f)
                lineToRelative(-7.51f, 7.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(96f, 169f)
                lineToRelative(-7.51f, 7.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(16f, -16f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineTo(112f, 151f)
                lineToRelative(7.51f, -7.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineTo(144f, 151f)
                lineToRelative(7.51f, -7.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(16f, 16f)
                arcTo(12f, 12f, 0f, false, true, 184.49f, 176.49f)
                close()
                moveTo(236f, 128f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(84f, 84f, 0f, true, false, -84f, 84f)
                arcTo(84.09f, 84.09f, 0f, false, false, 212f, 128f)
                close()
                moveTo(92f, 124f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 92f, 124f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 164f, 124f)
                close()
            }
        }.build()
        return _SmileyNervous!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyNervous: ImageVector? = null
