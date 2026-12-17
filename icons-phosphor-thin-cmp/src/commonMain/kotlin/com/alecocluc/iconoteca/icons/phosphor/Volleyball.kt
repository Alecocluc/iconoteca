package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Volleyball: ImageVector
    get() {
        if (_Volleyball != null) {
            return _Volleyball!!
        }
        _Volleyball = ImageVector.Builder(
            name = "Volleyball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(85f, 135.19f)
                arcToRelative(92f, 92f, 0f, false, true, -102.18f, 2.57f)
                lineTo(130.31f, 132f)
                horizontalLineToRelative(89.6f)
                arcTo(91.61f, 91.61f, 0f, false, true, 213f, 163.19f)
                close()
                moveTo(85.52f, 46.42f)
                arcTo(91.11f, 91.11f, 0f, false, true, 116f, 36.79f)
                arcTo(92f, 92f, 0f, false, true, 169.29f, 124f)
                horizontalLineToRelative(-39f)
                close()
                moveTo(219.91f, 124f)
                horizontalLineTo(177.29f)
                arcToRelative(100.06f, 100.06f, 0f, false, false, -46f, -87.93f)
                arcTo(92.11f, 92.11f, 0f, false, true, 219.91f, 124f)
                close()
                moveTo(78.59f, 50.42f)
                lineToRelative(21.3f, 36.89f)
                arcToRelative(100.09f, 100.09f, 0f, false, false, -53.16f, 83.77f)
                arcTo(91.92f, 91.92f, 0f, false, true, 78.59f, 50.42f)
                close()
                moveTo(55f, 183.94f)
                arcToRelative(92f, 92f, 0f, false, true, 48.87f, -89.7f)
                lineTo(123.38f, 128f)
                lineTo(78.59f, 205.58f)
                arcTo(92.75f, 92.75f, 0f, false, true, 55f, 183.94f)
                close()
                moveTo(128f, 220f)
                arcToRelative(91.37f, 91.37f, 0f, false, true, -42.48f, -10.42f)
                lineToRelative(21.3f, -36.89f)
                arcToRelative(100.07f, 100.07f, 0f, false, false, 99.1f, 4.16f)
                arcTo(92f, 92f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _Volleyball!!
    }

@Suppress("ObjectPropertyName")
private var _Volleyball: ImageVector? = null
