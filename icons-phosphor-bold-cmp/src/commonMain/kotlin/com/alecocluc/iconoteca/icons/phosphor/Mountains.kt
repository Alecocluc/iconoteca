package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Mountains: ImageVector
    get() {
        if (_Mountains != null) {
            return _Mountains!!
        }
        _Mountains = ImageVector.Builder(
            name = "Mountains",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 84f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 164f, 84f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 164f, 44f)
                close()
                moveToRelative(90.32f, 149.88f)
                lineTo(199.76f, 101.8f)
                arcTo(19.85f, 19.85f, 0f, false, false, 182.55f, 92f)
                horizontalLineToRelative(0f)
                arcToRelative(19.83f, 19.83f, 0f, false, false, -17.2f, 9.8f)
                lineToRelative(-18.7f, 31.55f)
                lineToRelative(-37.42f, -63.5f)
                arcToRelative(20f, 20f, 0f, false, false, -34.46f, 0f)
                lineTo(1.66f, 193.91f)
                arcTo(12f, 12f, 0f, false, false, 12f, 212f)
                horizontalLineTo(244f)
                arcToRelative(12f, 12f, 0f, false, false, 10.32f, -18.12f)
                close()
                moveTo(92f, 87.87f)
                lineTo(108.57f, 116f)
                horizontalLineTo(75.43f)
                close()
                moveTo(33f, 188f)
                lineToRelative(28.28f, -48f)
                horizontalLineToRelative(61.44f)
                lineToRelative(13.58f, 23.06f)
                lineToRelative(0f, 0.07f)
                lineTo(151f, 188f)
                close()
                moveToRelative(145.86f, 0f)
                lineTo(160.56f, 157f)
                lineToRelative(22f, -37.1f)
                lineTo(222.94f, 188f)
                close()
            }
        }.build()
        return _Mountains!!
    }

@Suppress("ObjectPropertyName")
private var _Mountains: ImageVector? = null
