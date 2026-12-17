package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SmileyNervous: ImageVector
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
                moveTo(180.24f, 163.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(160f, 160.49f)
                lineToRelative(-11.76f, 11.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(128f, 160.49f)
                lineToRelative(-11.76f, 11.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(96f, 160.49f)
                lineTo(84.24f, 172.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(16f, -16f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineTo(112f, 159.51f)
                lineToRelative(11.76f, -11.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineTo(144f, 159.51f)
                lineToRelative(11.76f, -11.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                close()
                moveTo(230f, 128f)
                arcTo(102f, 102f, 0f, true, true, 128f, 26f)
                arcTo(102.12f, 102.12f, 0f, false, true, 230f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(90f, 90f, 0f, true, false, -90f, 90f)
                arcTo(90.1f, 90.1f, 0f, false, false, 218f, 128f)
                close()
                moveTo(92f, 118f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 92f, 118f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 164f, 118f)
                close()
            }
        }.build()
        return _SmileyNervous!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyNervous: ImageVector? = null
