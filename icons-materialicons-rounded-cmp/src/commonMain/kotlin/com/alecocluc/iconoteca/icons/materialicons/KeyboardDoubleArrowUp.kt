package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KeyboardDoubleArrowUp: ImageVector
    get() {
        if (_KeyboardDoubleArrowUp != null) {
            return _KeyboardDoubleArrowUp!!
        }
        _KeyboardDoubleArrowUp = ImageVector.Builder(
            name = "KeyboardDoubleArrowUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.7f, 18.29f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineTo(12f, 14.42f)
                lineToRelative(3.88f, 3.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(12.7f, 12.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(6.7f, 16.88f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.7f, 11.7f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineTo(12f, 7.83f)
                lineToRelative(3.88f, 3.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(12.7f, 5.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(6.7f, 10.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowUp: ImageVector? = null
