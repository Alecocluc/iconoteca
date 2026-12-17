package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Record: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(0f, -160f)
                arcToRelative(68f, 68f, 0f, true, false, 68f, 68f)
                arcTo(68.07f, 68.07f, 0f, false, false, 128f, 60f)
                close()
                moveToRelative(0f, 128f)
                arcToRelative(60f, 60f, 0f, true, true, 60f, -60f)
                arcTo(60.07f, 60.07f, 0f, false, true, 128f, 188f)
                close()
            }
        }.build()
        return _Record!!
    }

@Suppress("ObjectPropertyName")
private var _Record: ImageVector? = null
