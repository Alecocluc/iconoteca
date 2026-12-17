package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Lamp: ImageVector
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
                moveTo(245.51f, 149.64f)
                lineToRelative(-48f, -112f)
                arcTo(6f, 6f, 0f, false, false, 192f, 34f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, -5.51f, 3.64f)
                lineToRelative(-48f, 112f)
                arcTo(6f, 6f, 0f, false, false, 16f, 158f)
                horizontalLineTo(122f)
                verticalLineToRelative(52f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(158f)
                horizontalLineToRelative(60f)
                verticalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(158f)
                horizontalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 5.51f, -8.36f)
                close()
                moveTo(25.1f, 146f)
                lineTo(68f, 46f)
                horizontalLineTo(188f)
                lineTo(230.9f, 146f)
                close()
            }
        }.build()
        return _Lamp!!
    }

@Suppress("ObjectPropertyName")
private var _Lamp: ImageVector? = null
