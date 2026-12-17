package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShareFat: ImageVector
    get() {
        if (_ShareFat != null) {
            return _ShareFat!!
        }
        _ShareFat = ImageVector.Builder(
            name = "ShareFat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.24f, 107.76f)
                lineToRelative(-80f, -80f)
                arcTo(6f, 6f, 0f, false, false, 146f, 32f)
                verticalLineTo(74.2f)
                curveToRelative(-54.48f, 3.59f, -120.39f, 55f, -127.93f, 120.66f)
                arcToRelative(10f, 10f, 0f, false, false, 17.23f, 8f)
                horizontalLineToRelative(0f)
                curveTo(46.56f, 190.85f, 87f, 152.6f, 146f, 150.13f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 10.24f, 4.24f)
                lineToRelative(80f, -80f)
                arcTo(6f, 6f, 0f, false, false, 236.24f, 107.76f)
                close()
                moveTo(158f, 177.52f)
                verticalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                curveToRelative(-27.73f, 0f, -54.76f, 7.25f, -80.32f, 21.55f)
                arcToRelative(193.38f, 193.38f, 0f, false, false, -40.81f, 30.65f)
                curveToRelative(4.7f, -26.56f, 20.16f, -52f, 44f, -72.27f)
                curveTo(98.47f, 97.94f, 127.29f, 86f, 152f, 86f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(46.49f)
                lineTo(223.51f, 112f)
                close()
            }
        }.build()
        return _ShareFat!!
    }

@Suppress("ObjectPropertyName")
private var _ShareFat: ImageVector? = null
