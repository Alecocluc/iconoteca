package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Keyhole: ImageVector
    get() {
        if (_Keyhole != null) {
            return _Keyhole!!
        }
        _Keyhole = ImageVector.Builder(
            name = "Keyhole",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(38f, -106f)
                arcToRelative(38f, 38f, 0f, true, false, -63.93f, 27.78f)
                lineTo(90.71f, 168.3f)
                arcTo(10f, 10f, 0f, false, false, 100f, 182f)
                horizontalLineToRelative(56f)
                arcToRelative(10f, 10f, 0f, false, false, 9.29f, -13.7f)
                lineToRelative(-11.36f, -28.52f)
                arcTo(38.14f, 38.14f, 0f, false, false, 166f, 112f)
                close()
                moveToRelative(-22.78f, 21.08f)
                arcToRelative(6f, 6f, 0f, false, false, -2.06f, 7.08f)
                lineTo(153.05f, 170f)
                horizontalLineTo(103f)
                lineToRelative(11.89f, -29.84f)
                arcToRelative(6f, 6f, 0f, false, false, -2.06f, -7.08f)
                arcToRelative(26f, 26f, 0f, true, true, 30.44f, 0f)
                close()
            }
        }.build()
        return _Keyhole!!
    }

@Suppress("ObjectPropertyName")
private var _Keyhole: ImageVector? = null
