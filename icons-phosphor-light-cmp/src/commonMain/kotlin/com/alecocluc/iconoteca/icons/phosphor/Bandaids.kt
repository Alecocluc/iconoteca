package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bandaids: ImageVector
    get() {
        if (_Bandaids != null) {
            return _Bandaids!!
        }
        _Bandaids = ImageVector.Builder(
            name = "Bandaids",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(181.74f, 128f)
                lineToRelative(29.13f, -29.13f)
                arcToRelative(38f, 38f, 0f, true, false, -53.74f, -53.74f)
                lineTo(128f, 74.26f)
                lineTo(98.87f, 45.13f)
                arcTo(38f, 38f, 0f, true, false, 45.13f, 98.87f)
                lineTo(74.26f, 128f)
                lineTo(45.13f, 157.13f)
                arcToRelative(38f, 38f, 0f, true, false, 53.74f, 53.74f)
                lineTo(128f, 181.74f)
                lineToRelative(29.13f, 29.13f)
                arcToRelative(38f, 38f, 0f, true, false, 53.74f, -53.74f)
                close()
                moveTo(165.62f, 53.62f)
                horizontalLineToRelative(0f)
                arcToRelative(26f, 26f, 0f, true, true, 36.76f, 36.77f)
                lineToRelative(-29.13f, 29.13f)
                lineTo(136.49f, 82.75f)
                close()
                moveTo(164.77f, 128f)
                lineTo(128f, 164.77f)
                lineTo(91.23f, 128f)
                lineTo(128f, 91.23f)
                close()
                moveTo(53.62f, 90.38f)
                arcTo(26f, 26f, 0f, true, true, 90.38f, 53.62f)
                lineToRelative(29.13f, 29.13f)
                lineTo(82.75f, 119.52f)
                close()
                moveToRelative(36.76f, 112f)
                arcToRelative(26f, 26f, 0f, true, true, -36.76f, -36.76f)
                lineToRelative(29.13f, -29.13f)
                lineToRelative(36.76f, 36.76f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(26f, 26f, 0f, false, true, -36.76f, 0f)
                lineToRelative(-29.14f, -29.13f)
                lineToRelative(36.77f, -36.77f)
                lineToRelative(29.13f, 29.14f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, 36.76f)
                close()
                moveTo(118f, 128f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 118f, 128f)
                close()
            }
        }.build()
        return _Bandaids!!
    }

@Suppress("ObjectPropertyName")
private var _Bandaids: ImageVector? = null
