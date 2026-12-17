package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SmileyXEyes: ImageVector
    get() {
        if (_SmileyXEyes != null) {
            return _SmileyXEyes!!
        }
        _SmileyXEyes = ImageVector.Builder(
            name = "SmileyXEyes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(60.24f, -117.76f)
                lineTo(176.49f, 112f)
                lineToRelative(11.75f, 11.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(168f, 120.49f)
                lineToRelative(-11.76f, 11.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(159.51f, 112f)
                lineToRelative(-11.75f, -11.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(168f, 103.51f)
                lineToRelative(11.76f, -11.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
                moveToRelative(-80f, 0f)
                lineTo(96.49f, 112f)
                lineToRelative(11.75f, 11.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(88f, 120.49f)
                lineTo(76.24f, 132.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(79.51f, 112f)
                lineTo(67.76f, 100.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(88f, 103.51f)
                lineTo(99.76f, 91.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
                moveTo(138f, 180f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 180f)
                close()
            }
        }.build()
        return _SmileyXEyes!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyXEyes: ImageVector? = null
