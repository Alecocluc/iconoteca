package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.User: ImageVector
    get() {
        if (_User != null) {
            return _User!!
        }
        _User = ImageVector.Builder(
            name = "User",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.46f, 214f)
                curveToRelative(-16.52f, -28.56f, -43f, -48.06f, -73.68f, -55.09f)
                arcToRelative(68f, 68f, 0f, true, false, -51.56f, 0f)
                curveToRelative(-30.64f, 7f, -57.16f, 26.53f, -73.68f, 55.09f)
                arcToRelative(4f, 4f, 0f, false, false, 6.92f, 4f)
                curveTo(55f, 184.19f, 89.62f, 164f, 128f, 164f)
                reflectiveCurveToRelative(73f, 20.19f, 92.54f, 54f)
                arcToRelative(4f, 4f, 0f, false, false, 3.46f, 2f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 2f, -0.54f)
                arcTo(4f, 4f, 0f, false, false, 227.46f, 214f)
                close()
                moveTo(68f, 96f)
                arcToRelative(60f, 60f, 0f, true, true, 60f, 60f)
                arcTo(60.07f, 60.07f, 0f, false, true, 68f, 96f)
                close()
            }
        }.build()
        return _User!!
    }

@Suppress("ObjectPropertyName")
private var _User: ImageVector? = null
