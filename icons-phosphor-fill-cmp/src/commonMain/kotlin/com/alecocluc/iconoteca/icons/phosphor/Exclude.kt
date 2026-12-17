package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Exclude: ImageVector
    get() {
        if (_Exclude != null) {
            return _Exclude!!
        }
        _Exclude = ImageVector.Builder(
            name = "Exclude",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 160f)
                arcTo(80f, 80f, 0f, false, true, 81.36f, 174.64f)
                arcToRelative(80f, 80f, 0f, false, false, 93.28f, -93.28f)
                arcTo(80f, 80f, 0f, false, true, 240f, 160f)
                close()
                moveTo(160f, 80f)
                arcToRelative(80.29f, 80.29f, 0f, false, true, 14.64f, 1.36f)
                arcToRelative(80f, 80f, 0f, true, false, -93.28f, 93.28f)
                arcTo(80f, 80f, 0f, false, true, 160f, 80f)
                close()
            }
        }.build()
        return _Exclude!!
    }

@Suppress("ObjectPropertyName")
private var _Exclude: ImageVector? = null
