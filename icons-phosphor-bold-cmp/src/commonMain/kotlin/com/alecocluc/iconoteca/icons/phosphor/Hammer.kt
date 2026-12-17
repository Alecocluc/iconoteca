package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Hammer: ImageVector
    get() {
        if (_Hammer != null) {
            return _Hammer!!
        }
        _Hammer = ImageVector.Builder(
            name = "Hammer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250.18f, 105.17f)
                lineTo(186.71f, 41.25f)
                arcToRelative(100.11f, 100.11f, 0f, false, false, -141.43f, 0f)
                lineToRelative(-0.13f, 0.14f)
                lineTo(31.37f, 55.61f)
                arcToRelative(12f, 12f, 0f, true, false, 17.24f, 16.7f)
                lineTo(62.32f, 58.16f)
                arcTo(75.68f, 75.68f, 0f, false, true, 77.49f, 46.43f)
                lineTo(119f, 88f)
                lineTo(25.85f, 181.16f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.29f)
                lineToRelative(20.69f, 20.69f)
                arcToRelative(20f, 20f, 0f, false, false, 28.28f, 0f)
                lineTo(168f, 137f)
                lineToRelative(1.51f, 1.51f)
                horizontalLineToRelative(0f)
                lineToRelative(23.65f, 23.66f)
                arcToRelative(20f, 20f, 0f, false, false, 28.29f, 0f)
                lineToRelative(28.69f, -28.7f)
                arcTo(20f, 20f, 0f, false, false, 250.18f, 105.17f)
                close()
                moveTo(60.68f, 210.34f)
                lineToRelative(-15f, -15f)
                lineTo(108f, 133f)
                lineToRelative(15f, 15f)
                close()
                moveTo(140f, 131f)
                lineToRelative(-15f, -15f)
                lineToRelative(19.51f, -19.51f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                lineTo(102.24f, 37.24f)
                arcToRelative(75.94f, 75.94f, 0f, false, true, 67.47f, 20.95f)
                lineToRelative(31.44f, 31.67f)
                lineTo(178f, 113f)
                lineToRelative(-1.51f, -1.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                close()
                moveToRelative(67.32f, 11.31f)
                lineTo(195f, 130f)
                lineToRelative(23.09f, -23.09f)
                lineToRelative(12.3f, 12.39f)
                close()
            }
        }.build()
        return _Hammer!!
    }

@Suppress("ObjectPropertyName")
private var _Hammer: ImageVector? = null
