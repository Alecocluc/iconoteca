package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Hexagon: ImageVector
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
                moveTo(225.6f, 62.64f)
                lineToRelative(-88f, -48.17f)
                arcToRelative(19.91f, 19.91f, 0f, false, false, -19.2f, 0f)
                lineToRelative(-88f, 48.17f)
                arcTo(20f, 20f, 0f, false, false, 20f, 80.19f)
                verticalLineToRelative(95.62f)
                arcToRelative(20f, 20f, 0f, false, false, 10.4f, 17.55f)
                lineToRelative(88f, 48.17f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 19.2f, 0f)
                lineToRelative(88f, -48.17f)
                arcTo(20f, 20f, 0f, false, false, 236f, 175.81f)
                verticalLineTo(80.19f)
                arcTo(20f, 20f, 0f, false, false, 225.6f, 62.64f)
                close()
                moveTo(212f, 173.44f)
                lineToRelative(-84f, 46f)
                lineToRelative(-84f, -46f)
                verticalLineTo(82.56f)
                lineToRelative(84f, -46f)
                lineToRelative(84f, 46f)
                close()
            }
        }.build()
        return _Hexagon!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon: ImageVector? = null
