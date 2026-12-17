package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Lightbulb: ImageVector
    get() {
        if (_Lightbulb != null) {
            return _Lightbulb!!
        }
        _Lightbulb = ImageVector.Builder(
            name = "Lightbulb",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 232f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(80f)
                arcTo(4f, 4f, 0f, false, true, 172f, 232f)
                close()
                moveToRelative(40f, -128f)
                arcToRelative(83.59f, 83.59f, 0f, false, true, -32.11f, 66.06f)
                arcTo(20.2f, 20.2f, 0f, false, false, 172f, 186f)
                verticalLineToRelative(6f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineToRelative(-6f)
                arcToRelative(20f, 20f, 0f, false, false, -7.76f, -15.81f)
                arcTo(83.58f, 83.58f, 0f, false, true, 44f, 104.47f)
                curveTo(43.75f, 59f, 80.52f, 21.09f, 126f, 20f)
                arcToRelative(84f, 84f, 0f, false, true, 86f, 84f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(76f, 76f, 0f, false, false, -77.83f, -76f)
                curveTo(85f, 29f, 51.77f, 63.27f, 52f, 104.43f)
                arcToRelative(75.62f, 75.62f, 0f, false, false, 29.17f, 59.43f)
                arcTo(28f, 28f, 0f, false, true, 92f, 186f)
                verticalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineToRelative(-6f)
                arcToRelative(28.14f, 28.14f, 0f, false, true, 10.94f, -22.2f)
                arcTo(75.62f, 75.62f, 0f, false, false, 204f, 104f)
                close()
                moveTo(136.66f, 52.06f)
                arcToRelative(4f, 4f, 0f, false, false, -1.32f, 7.88f)
                curveTo(153.53f, 63f, 169f, 78.45f, 172.06f, 96.67f)
                arcTo(4f, 4f, 0f, false, false, 176f, 100f)
                arcToRelative(3.88f, 3.88f, 0f, false, false, 0.67f, -0.06f)
                arcToRelative(4f, 4f, 0f, false, false, 3.27f, -4.61f)
                arcTo(53.51f, 53.51f, 0f, false, false, 136.66f, 52.06f)
                close()
            }
        }.build()
        return _Lightbulb!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb: ImageVector? = null
