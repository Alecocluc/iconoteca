package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KeyboardDoubleArrowLeft: ImageVector
    get() {
        if (_KeyboardDoubleArrowLeft != null) {
            return _KeyboardDoubleArrowLeft!!
        }
        _KeyboardDoubleArrowLeft = ImageVector.Builder(
            name = "KeyboardDoubleArrowLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.29f, 17.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(14.42f, 12f)
                lineToRelative(3.88f, -3.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                lineTo(12.3f, 11.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.38f, 0.38f, 1.01f, 0.38f, 1.4f, -0.01f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.7f, 17.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(7.83f, 12f)
                lineToRelative(3.88f, -3.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                lineTo(5.71f, 11.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.38f, 0.38f, 1.01f, 0.38f, 1.4f, -0.01f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowLeft: ImageVector? = null
