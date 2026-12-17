package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Lamp: ImageVector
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
                moveTo(251f, 147.27f)
                lineToRelative(-48f, -112f)
                arcTo(12f, 12f, 0f, false, false, 192f, 28f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, -11f, 7.27f)
                lineToRelative(-48f, 112f)
                arcTo(12f, 12f, 0f, false, false, 16f, 164f)
                horizontalLineTo(116f)
                verticalLineToRelative(40f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(164f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(164f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 11f, -16.73f)
                close()
                moveTo(34.2f, 140f)
                lineTo(71.91f, 52f)
                horizontalLineTo(184.09f)
                lineToRelative(37.71f, 88f)
                close()
            }
        }.build()
        return _Lamp!!
    }

@Suppress("ObjectPropertyName")
private var _Lamp: ImageVector? = null
