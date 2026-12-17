package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SmileyXEyes: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(60.49f, -92.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(164f, 129f)
                lineToRelative(-7.51f, 7.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(147f, 112f)
                lineToRelative(-7.52f, -7.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(164f, 95f)
                lineToRelative(7.51f, -7.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(181f, 112f)
                close()
                moveToRelative(-72f, 17f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(92f, 129f)
                lineToRelative(-7.51f, 7.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(75f, 112f)
                lineToRelative(-7.52f, -7.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(92f, 95f)
                lineToRelative(7.51f, -7.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(109f, 112f)
                lineToRelative(7.52f, 7.51f)
                arcTo(12f, 12f, 0f, false, true, 116.49f, 136.49f)
                close()
                moveTo(144f, 180f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 180f)
                close()
            }
        }.build()
        return _SmileyXEyes!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyXEyes: ImageVector? = null
