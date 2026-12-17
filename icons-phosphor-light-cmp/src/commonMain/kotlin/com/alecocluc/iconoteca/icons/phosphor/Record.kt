package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Record: ImageVector
    get() {
        if (_Record != null) {
            return _Record!!
        }
        _Record = ImageVector.Builder(
            name = "Record",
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
                moveToRelative(0f, -160f)
                arcToRelative(70f, 70f, 0f, true, false, 70f, 70f)
                arcTo(70.08f, 70.08f, 0f, false, false, 128f, 58f)
                close()
                moveToRelative(0f, 128f)
                arcToRelative(58f, 58f, 0f, true, true, 58f, -58f)
                arcTo(58.07f, 58.07f, 0f, false, true, 128f, 186f)
                close()
            }
        }.build()
        return _Record!!
    }

@Suppress("ObjectPropertyName")
private var _Record: ImageVector? = null
