package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CodeOff: ImageVector
    get() {
        if (_CodeOff != null) {
            return _CodeOff!!
        }
        _CodeOff = ImageVector.Builder(
            name = "CodeOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.17f, 12f)
                lineToRelative(-3.88f, -3.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineToRelative(-2.88f, 2.88f)
                lineTo(17f, 14.17f)
                lineTo(19.17f, 12f)
                close()
                moveTo(2.1f, 4.93f)
                lineToRelative(3.49f, 3.49f)
                lineToRelative(-2.88f, 2.88f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(7.3f, 17.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(4.83f, 12f)
                lineTo(7f, 9.83f)
                lineTo(19.07f, 21.9f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveToRelative(-0.39f, 0.4f, -0.39f, 1.03f, 0f, 1.42f)
                close()
            }
        }.build()
        return _CodeOff!!
    }

@Suppress("ObjectPropertyName")
private var _CodeOff: ImageVector? = null
