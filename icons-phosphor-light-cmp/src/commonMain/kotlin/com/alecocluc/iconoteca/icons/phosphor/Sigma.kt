package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Sigma: ImageVector
    get() {
        if (_Sigma != null) {
            return _Sigma!!
        }
        _Sigma = ImageVector.Builder(
            name = "Sigma",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186f, 72f)
                verticalLineTo(54f)
                horizontalLineTo(76.48f)
                lineToRelative(56.21f, 70.25f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 7.5f)
                lineTo(76.48f, 202f)
                horizontalLineTo(186f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, -4.69f, -9.75f)
                lineToRelative(61f, -76.25f)
                lineToRelative(-61f, -76.25f)
                arcTo(6f, 6f, 0f, false, true, 64f, 42f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
            }
        }.build()
        return _Sigma!!
    }

@Suppress("ObjectPropertyName")
private var _Sigma: ImageVector? = null
