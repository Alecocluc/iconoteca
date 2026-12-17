package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Octagon: ImageVector
    get() {
        if (_Octagon != null) {
            return _Octagon!!
        }
        _Octagon = ImageVector.Builder(
            name = "Octagon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.14f, 77.41f)
                lineTo(178.59f, 25.86f)
                arcTo(19.85f, 19.85f, 0f, false, false, 164.45f, 20f)
                horizontalLineTo(91.55f)
                arcToRelative(19.85f, 19.85f, 0f, false, false, -14.14f, 5.86f)
                lineTo(25.86f, 77.41f)
                arcTo(19.85f, 19.85f, 0f, false, false, 20f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(19.85f, 19.85f, 0f, false, false, 5.86f, 14.14f)
                lineToRelative(51.55f, 51.55f)
                arcTo(19.85f, 19.85f, 0f, false, false, 91.55f, 236f)
                horizontalLineToRelative(72.9f)
                arcToRelative(19.85f, 19.85f, 0f, false, false, 14.14f, -5.86f)
                lineToRelative(51.55f, -51.55f)
                arcTo(19.85f, 19.85f, 0f, false, false, 236f, 164.45f)
                verticalLineTo(91.55f)
                arcTo(19.85f, 19.85f, 0f, false, false, 230.14f, 77.41f)
                close()
                moveTo(212f, 162.79f)
                lineTo(162.79f, 212f)
                horizontalLineTo(93.21f)
                lineTo(44f, 162.79f)
                verticalLineTo(93.21f)
                lineTo(93.21f, 44f)
                horizontalLineToRelative(69.58f)
                lineTo(212f, 93.21f)
                close()
            }
        }.build()
        return _Octagon!!
    }

@Suppress("ObjectPropertyName")
private var _Octagon: ImageVector? = null
