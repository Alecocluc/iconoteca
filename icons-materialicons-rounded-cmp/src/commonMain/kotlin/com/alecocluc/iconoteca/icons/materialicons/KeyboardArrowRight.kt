package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KeyboardArrowRight: ImageVector
    get() {
        if (_KeyboardArrowRight != null) {
            return _KeyboardArrowRight!!
        }
        _KeyboardArrowRight = ImageVector.Builder(
            name = "KeyboardArrowRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.29f, 15.88f)
                lineTo(13.17f, 12f)
                lineTo(9.29f, 8.12f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineTo(10.7f, 17.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                curveToRelative(-0.38f, -0.39f, -0.39f, -1.03f, 0f, -1.42f)
                close()
            }
        }.build()
        return _KeyboardArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardArrowRight: ImageVector? = null
