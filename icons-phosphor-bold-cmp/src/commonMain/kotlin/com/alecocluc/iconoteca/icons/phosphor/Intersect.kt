package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Intersect: ImageVector
    get() {
        if (_Intersect != null) {
            return _Intersect!!
        }
        _Intersect = ImageVector.Builder(
            name = "Intersect",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178f, 78f)
                arcTo(84f, 84f, 0f, true, false, 78f, 178f)
                arcTo(84f, 84f, 0f, true, false, 178f, 78f)
                close()
                moveToRelative(-22.19f, 22.19f)
                arcToRelative(59.57f, 59.57f, 0f, false, true, -9.81f, 28.9f)
                lineTo(126.94f, 110f)
                arcTo(59.57f, 59.57f, 0f, false, true, 155.84f, 100.16f)
                close()
                moveToRelative(-79.5f, 52.51f)
                arcToRelative(60f, 60f, 0f, true, true, 76.33f, -76.33f)
                arcTo(84.11f, 84.11f, 0f, false, false, 76.34f, 152.67f)
                close()
                moveToRelative(23.82f, 3.17f)
                arcToRelative(59.57f, 59.57f, 0f, false, true, 9.81f, -28.9f)
                lineTo(129.06f, 146f)
                arcTo(59.57f, 59.57f, 0f, false, true, 100.16f, 155.84f)
                close()
                moveTo(160f, 220f)
                arcToRelative(60.09f, 60.09f, 0f, false, true, -56.67f, -40.34f)
                arcToRelative(84.11f, 84.11f, 0f, false, false, 76.33f, -76.33f)
                arcTo(60f, 60f, 0f, false, true, 160f, 220f)
                close()
            }
        }.build()
        return _Intersect!!
    }

@Suppress("ObjectPropertyName")
private var _Intersect: ImageVector? = null
