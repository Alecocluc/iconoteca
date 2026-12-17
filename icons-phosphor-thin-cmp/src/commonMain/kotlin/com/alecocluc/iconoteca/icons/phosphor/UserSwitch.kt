package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UserSwitch: ImageVector
    get() {
        if (_UserSwitch != null) {
            return _UserSwitch!!
        }
        _UserSwitch = ImageVector.Builder(
            name = "UserSwitch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250.83f, 130.83f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, -5.66f)
                lineTo(220f, 142.34f)
                verticalLineTo(128f)
                arcTo(92f, 92f, 0f, false, false, 53.25f, 74.34f)
                arcToRelative(4f, 4f, 0f, false, true, -6.5f, -4.68f)
                arcTo(100f, 100f, 0f, false, true, 228f, 128f)
                verticalLineToRelative(14.34f)
                lineToRelative(17.17f, -17.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
                moveToRelative(-41.6f, 55.51f)
                arcTo(100f, 100f, 0f, false, true, 28f, 128f)
                verticalLineTo(113.66f)
                lineTo(10.83f, 130.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(24f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(24f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(36f, 113.66f)
                verticalLineTo(128f)
                arcToRelative(91.69f, 91.69f, 0f, false, false, 26.83f, 64.87f)
                arcToRelative(75.61f, 75.61f, 0f, false, true, 44.51f, -34f)
                arcToRelative(44f, 44f, 0f, true, true, 41.32f, 0f)
                arcToRelative(75.57f, 75.57f, 0f, false, true, 44.52f, 34.07f)
                arcToRelative(91.34f, 91.34f, 0f, false, false, 9.56f, -11.24f)
                arcToRelative(4f, 4f, 0f, true, true, 6.49f, 4.68f)
                close()
                moveTo(128f, 156f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                arcTo(36f, 36f, 0f, false, false, 128f, 156f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(92.23f, 92.23f, 0f, false, false, 59.14f, -21.57f)
                arcToRelative(68f, 68f, 0f, false, false, -118.27f, 0f)
                arcTo(91.56f, 91.56f, 0f, false, false, 128f, 220f)
                close()
            }
        }.build()
        return _UserSwitch!!
    }

@Suppress("ObjectPropertyName")
private var _UserSwitch: ImageVector? = null
