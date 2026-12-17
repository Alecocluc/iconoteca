package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CloudRain: ImageVector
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
                moveTo(155.33f, 194.22f)
                lineToRelative(-32f, 48f)
                arcToRelative(4f, 4f, 0f, true, true, -6.66f, -4.44f)
                lineToRelative(32f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 6.66f, 4.44f)
                close()
                moveTo(228f, 92f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, 72f)
                horizontalLineTo(130.14f)
                lineTo(99.33f, 210.22f)
                arcToRelative(4f, 4f, 0f, true, true, -6.66f, -4.44f)
                lineTo(120.53f, 164f)
                horizontalLineTo(76f)
                arcTo(48f, 48f, 0f, true, true, 87.51f, 69.39f)
                arcTo(72.08f, 72.08f, 0f, false, true, 228f, 92f)
                close()
                moveToRelative(-8f, 0f)
                arcTo(64.06f, 64.06f, 0f, false, false, 92f, 88.23f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, -0.46f)
                arcToRelative(71.63f, 71.63f, 0f, false, true, 1.42f, -10.65f)
                arcTo(40f, 40f, 0f, true, false, 76f, 156f)
                horizontalLineToRelative(80f)
                arcTo(64.07f, 64.07f, 0f, false, false, 220f, 92f)
                close()
            }
        }.build()
        return _CloudRain!!
    }

@Suppress("ObjectPropertyName")
private var _CloudRain: ImageVector? = null
