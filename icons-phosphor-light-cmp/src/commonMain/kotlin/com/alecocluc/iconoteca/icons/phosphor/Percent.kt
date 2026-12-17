package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Percent: ImageVector
    get() {
        if (_Percent != null) {
            return _Percent!!
        }
        _Percent = ImageVector.Builder(
            name = "Percent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.24f, 60.23f)
                lineToRelative(-144f, 144f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(144f, -144f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, 8.49f)
                close()
                moveTo(52f, 100f)
                arcTo(34f, 34f, 0f, true, true, 76f, 110f)
                arcTo(33.78f, 33.78f, 0f, false, true, 52f, 100f)
                close()
                moveToRelative(2f, -24f)
                arcToRelative(22f, 22f, 0f, true, false, 6.44f, -15.56f)
                arcTo(21.86f, 21.86f, 0f, false, false, 54f, 76f)
                close()
                moveTo(214f, 180f)
                arcTo(34f, 34f, 0f, true, true, 204f, 156f)
                arcTo(33.78f, 33.78f, 0f, false, true, 214f, 180f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(21.87f, 21.87f, 0f, false, false, -6.44f, -15.56f)
                horizontalLineToRelative(0f)
                arcTo(22f, 22f, 0f, true, false, 202f, 180f)
                close()
            }
        }.build()
        return _Percent!!
    }

@Suppress("ObjectPropertyName")
private var _Percent: ImageVector? = null
