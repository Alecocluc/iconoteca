package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Nut: ImageVector
    get() {
        if (_Nut != null) {
            return _Nut!!
        }
        _Nut = ImageVector.Builder(
            name = "Nut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(76f, 128f)
                arcToRelative(52f, 52f, 0f, true, false, 52f, -52f)
                arcTo(52.05f, 52.05f, 0f, false, false, 76f, 128f)
                close()
                moveToRelative(80f, 0f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 156f, 128f)
                close()
                moveToRelative(69.6f, -65.36f)
                lineToRelative(-88f, -48.17f)
                arcToRelative(19.91f, 19.91f, 0f, false, false, -19.2f, 0f)
                lineToRelative(-88f, 48.17f)
                arcTo(20f, 20f, 0f, false, false, 20f, 80.19f)
                verticalLineToRelative(95.62f)
                arcToRelative(20f, 20f, 0f, false, false, 10.4f, 17.55f)
                lineToRelative(88f, 48.17f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 19.2f, 0f)
                lineToRelative(88f, -48.17f)
                horizontalLineToRelative(0f)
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
        return _Nut!!
    }

@Suppress("ObjectPropertyName")
private var _Nut: ImageVector? = null
