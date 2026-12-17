package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Lamp: ImageVector
    get() {
        if (_Lamp != null) {
            return _Lamp!!
        }
        _Lamp = ImageVector.Builder(
            name = "Lamp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.68f, 150.42f)
                lineToRelative(-48f, -112f)
                arcTo(4f, 4f, 0f, false, false, 192f, 36f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -3.68f, 2.42f)
                lineToRelative(-48f, 112f)
                arcTo(4f, 4f, 0f, false, false, 16f, 156f)
                horizontalLineTo(124f)
                verticalLineToRelative(56f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(156f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(156f)
                horizontalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 3.68f, -5.58f)
                close()
                moveTo(22.07f, 148f)
                lineTo(66.64f, 44f)
                horizontalLineTo(189.36f)
                lineToRelative(44.57f, 104f)
                close()
            }
        }.build()
        return _Lamp!!
    }

@Suppress("ObjectPropertyName")
private var _Lamp: ImageVector? = null
