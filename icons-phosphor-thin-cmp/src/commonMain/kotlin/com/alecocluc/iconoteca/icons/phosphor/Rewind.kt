package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Rewind: ImageVector
    get() {
        if (_Rewind != null) {
            return _Rewind!!
        }
        _Rewind = ImageVector.Builder(
            name = "Rewind",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.85f, 61.48f)
                arcToRelative(12f, 12f, 0f, false, false, -12.18f, 0.39f)
                lineTo(124f, 116.43f)
                verticalLineTo(71.84f)
                arcToRelative(11.66f, 11.66f, 0f, false, false, -6.15f, -10.36f)
                arcToRelative(12f, 12f, 0f, false, false, -12.18f, 0.39f)
                lineTo(17.48f, 118f)
                arcToRelative(11.81f, 11.81f, 0f, false, false, 0f, 19.94f)
                lineToRelative(88.19f, 56.16f)
                arcToRelative(12f, 12f, 0f, false, false, 12.18f, 0.39f)
                arcTo(11.66f, 11.66f, 0f, false, false, 124f, 184.16f)
                verticalLineTo(139.57f)
                lineToRelative(85.67f, 54.56f)
                arcToRelative(12f, 12f, 0f, false, false, 12.18f, 0.39f)
                arcTo(11.66f, 11.66f, 0f, false, false, 228f, 184.16f)
                verticalLineTo(71.84f)
                arcTo(11.66f, 11.66f, 0f, false, false, 221.85f, 61.48f)
                close()
                moveTo(116f, 184.16f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, -2f, 3.35f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, -4f, -0.13f)
                lineTo(21.78f, 131.22f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 0f, -6.44f)
                lineTo(110f, 68.62f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 2.13f, -0.63f)
                arcToRelative(4f, 4f, 0f, false, true, 1.91f, 0.5f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, 2f, 3.35f)
                close()
                moveToRelative(104f, 0f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, -2f, 3.35f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, -4f, -0.13f)
                lineToRelative(-88.18f, -56.16f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 0f, -6.44f)
                lineTo(214f, 68.62f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 2.13f, -0.63f)
                arcToRelative(4f, 4f, 0f, false, true, 1.91f, 0.5f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, 2f, 3.35f)
                close()
            }
        }.build()
        return _Rewind!!
    }

@Suppress("ObjectPropertyName")
private var _Rewind: ImageVector? = null
