package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Modx: ImageVector
    get() {
        if (_Modx != null) {
            return _Modx!!
        }
        _Modx = ImageVector.Builder(
            name = "Modx",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(356f, 241.8f)
                lineToRelative(36.7f, 23.7f)
                lineToRelative(0f, 214.5f)
                lineToRelative(-133f, -83.8f)
                lineToRelative(96.3f, -154.4f)
                close()
                moveTo(440f, 75f)
                lineToRelative(-213.7f, 0f)
                lineToRelative(-23f, 37.8f)
                lineToRelative(153.5f, 96.5f)
                lineToRelative(83.2f, -134.3f)
                close()
                moveTo(351f, 217.8f)
                lineToRelative(-295.8f, -185.8f)
                lineToRelative(0f, 214.5f)
                lineToRelative(46f, 29f)
                lineToRelative(249.8f, -57.7f)
                close()
                moveTo(97f, 294.2f)
                lineTo(8f, 437f)
                lineTo(221.7f, 437f)
                lineTo(346.7f, 236.5f)
                lineTo(97f, 294.2f)
                close()
            }
        }.build()
        return _Modx!!
    }

@Suppress("ObjectPropertyName")
private var _Modx: ImageVector? = null
