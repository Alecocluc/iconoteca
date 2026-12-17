package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Toptal: ImageVector
    get() {
        if (_Toptal != null) {
            return _Toptal!!
        }
        _Toptal = ImageVector.Builder(
            name = "Toptal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.227f, 10.038f)
                lineTo(10.188f, 0f)
                lineToRelative(-2.04f, 2.04f)
                lineToRelative(3.773f, 3.769f)
                lineToRelative(-8.155f, 8.153f)
                lineTo(13.807f, 24f)
                lineToRelative(2.039f, -2.039f)
                lineToRelative(-3.772f, -3.771f)
                lineToRelative(8.16f, -8.152f)
                horizontalLineToRelative(-0.007f)
                close()
                moveTo(8.301f, 14.269f)
                lineToRelative(6.066f, -6.063f)
                lineToRelative(1.223f, 1.223f)
                lineToRelative(-6.064f, 6.113f)
                lineToRelative(-1.223f, -1.26f)
                lineToRelative(-0.002f, -0.013f)
                close()
            }
        }.build()
        return _Toptal!!
    }

@Suppress("ObjectPropertyName")
private var _Toptal: ImageVector? = null
