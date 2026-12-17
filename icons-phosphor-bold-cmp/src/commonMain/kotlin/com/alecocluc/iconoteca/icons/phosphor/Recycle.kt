package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Recycle: ImageVector
    get() {
        if (_Recycle != null) {
            return _Recycle!!
        }
        _Recycle = ImageVector.Builder(
            name = "Recycle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(28f, 28f, 0f, false, true, -24.23f, -42f)
                lineToRelative(29.45f, -50.88f)
                lineToRelative(-4.76f, 1.27f)
                arcToRelative(12f, 12f, 0f, true, true, -6.2f, -23.18f)
                lineToRelative(32.77f, -8.77f)
                arcToRelative(12f, 12f, 0f, false, true, 14.69f, 8.48f)
                lineToRelative(8.79f, 32.77f)
                arcToRelative(12f, 12f, 0f, true, true, -23.17f, 6.22f)
                lineTo(66.08f, 139f)
                lineToRelative(-29.5f, 51f)
                arcTo(4f, 4f, 0f, false, false, 40f, 196f)
                horizontalLineTo(88f)
                arcTo(12f, 12f, 0f, false, true, 100f, 208f)
                close()
                moveTo(128f, 36f)
                arcToRelative(3.87f, 3.87f, 0f, false, true, 3.46f, 2f)
                lineToRelative(29.45f, 50.87f)
                lineToRelative(-4.75f, -1.27f)
                arcTo(12f, 12f, 0f, true, false, 150f, 110.78f)
                lineToRelative(32.77f, 8.79f)
                arcToRelative(12f, 12f, 0f, false, false, 14.69f, -8.48f)
                lineTo(206.2f, 78.3f)
                arcTo(12f, 12f, 0f, true, false, 183f, 72.08f)
                lineToRelative(-1.31f, 4.86f)
                lineTo(152.23f, 26f)
                arcToRelative(28f, 28f, 0f, false, false, -48.46f, 0f)
                lineTo(80.61f, 66f)
                arcToRelative(12f, 12f, 0f, true, false, 20.77f, 12f)
                lineToRelative(23.16f, -40f)
                arcTo(3.87f, 3.87f, 0f, false, true, 128f, 36f)
                close()
                moveTo(240.19f, 178f)
                lineToRelative(-23.14f, -40f)
                arcToRelative(12f, 12f, 0f, true, false, -20.77f, 12f)
                lineToRelative(23.14f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, -3.46f, 6f)
                horizontalLineTo(157f)
                lineToRelative(3.51f, -3.51f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, -17f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(24f, 24f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, -17f)
                lineTo(157f, 220f)
                horizontalLineToRelative(59f)
                arcToRelative(28f, 28f, 0f, false, false, 24.23f, -42f)
                close()
            }
        }.build()
        return _Recycle!!
    }

@Suppress("ObjectPropertyName")
private var _Recycle: ImageVector? = null
