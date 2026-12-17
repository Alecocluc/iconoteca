package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CloudRain: ImageVector
    get() {
        if (_CloudRain != null) {
            return _CloudRain!!
        }
        _CloudRain = ImageVector.Builder(
            name = "CloudRain",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 12f)
                arcTo(80.22f, 80.22f, 0f, false, false, 82.39f, 60.36f)
                arcTo(56.76f, 56.76f, 0f, false, false, 76f, 60f)
                arcToRelative(56f, 56f, 0f, false, false, 0f, 112f)
                horizontalLineToRelative(29.58f)
                lineTo(86f, 201.34f)
                arcToRelative(12f, 12f, 0f, true, false, 20f, 13.32f)
                lineTo(134.42f, 172f)
                horizontalLineTo(156f)
                arcToRelative(80f, 80f, 0f, false, false, 0f, -160f)
                close()
                moveToRelative(0f, 136f)
                horizontalLineTo(76f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -64f)
                horizontalLineToRelative(0.28f)
                curveToRelative(-0.11f, 1.1f, -0.2f, 2.2f, -0.26f, 3.3f)
                arcToRelative(12f, 12f, 0f, true, false, 24f, 1.39f)
                arcTo(56.06f, 56.06f, 0f, true, true, 156f, 148f)
                close()
                moveToRelative(0.65f, 58.66f)
                lineToRelative(-26.67f, 40f)
                arcToRelative(12f, 12f, 0f, true, true, -20f, -13.32f)
                lineToRelative(26.66f, -40f)
                arcToRelative(12f, 12f, 0f, true, true, 20f, 13.32f)
                close()
            }
        }.build()
        return _CloudRain!!
    }

@Suppress("ObjectPropertyName")
private var _CloudRain: ImageVector? = null
