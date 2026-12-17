package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Hexagon: ImageVector
    get() {
        if (_Hexagon != null) {
            return _Hexagon!!
        }
        _Hexagon = ImageVector.Builder(
            name = "Hexagon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 80.18f)
                verticalLineToRelative(95.64f)
                arcToRelative(16f, 16f, 0f, false, true, -8.32f, 14f)
                lineToRelative(-88f, 48.17f)
                arcToRelative(15.88f, 15.88f, 0f, false, true, -15.36f, 0f)
                lineToRelative(-88f, -48.17f)
                arcToRelative(16f, 16f, 0f, false, true, -8.32f, -14f)
                verticalLineTo(80.18f)
                arcToRelative(16f, 16f, 0f, false, true, 8.32f, -14f)
                lineToRelative(88f, -48.17f)
                arcToRelative(15.88f, 15.88f, 0f, false, true, 15.36f, 0f)
                lineToRelative(88f, 48.17f)
                arcTo(16f, 16f, 0f, false, true, 232f, 80.18f)
                close()
            }
        }.build()
        return _Hexagon!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon: ImageVector? = null
