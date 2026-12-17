package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KeyboardArrowLeft: ImageVector
    get() {
        if (_KeyboardArrowLeft != null) {
            return _KeyboardArrowLeft!!
        }
        _KeyboardArrowLeft = ImageVector.Builder(
            name = "KeyboardArrowLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.71f, 15.88f)
                lineTo(10.83f, 12f)
                lineToRelative(3.88f, -3.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                lineTo(8.71f, 11.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.38f, -0.39f, 0.39f, -1.03f, 0f, -1.42f)
                close()
            }
        }.build()
        return _KeyboardArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardArrowLeft: ImageVector? = null
