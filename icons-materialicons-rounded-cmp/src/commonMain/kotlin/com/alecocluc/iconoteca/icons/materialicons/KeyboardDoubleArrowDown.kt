package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KeyboardDoubleArrowDown: ImageVector
    get() {
        if (_KeyboardDoubleArrowDown != null) {
            return _KeyboardDoubleArrowDown!!
        }
        _KeyboardDoubleArrowDown = ImageVector.Builder(
            name = "KeyboardDoubleArrowDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.29f, 5.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(12f, 9.58f)
                lineTo(8.11f, 5.7f)
                arcTo(0.996f, 0.996f, 0f, true, false, 6.7f, 7.11f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(4.59f, -4.59f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, 0f, -1.4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.29f, 12.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(12f, 16.17f)
                lineToRelative(-3.88f, -3.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(4.59f, -4.59f)
                arcToRelative(0.993f, 0.993f, 0f, false, false, -0.01f, -1.4f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowDown: ImageVector? = null
