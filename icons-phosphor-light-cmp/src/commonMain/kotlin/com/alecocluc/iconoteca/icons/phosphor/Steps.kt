package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Steps: ImageVector
    get() {
        if (_Steps != null) {
            return _Steps!!
        }
        _Steps = ImageVector.Builder(
            name = "Steps",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(190f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(134f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(78f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(66f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(50f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(50f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(56f)
                arcTo(6f, 6f, 0f, false, true, 246f, 56f)
                close()
            }
        }.build()
        return _Steps!!
    }

@Suppress("ObjectPropertyName")
private var _Steps: ImageVector? = null
