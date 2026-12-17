package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextAUnderline: ImageVector
    get() {
        if (_TextAUnderline != null) {
            return _TextAUnderline!!
        }
        _TextAUnderline = ImageVector.Builder(
            name = "TextAUnderline",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(61.45f, 173.43f)
                arcToRelative(6f, 6f, 0f, false, false, 8f, -2.88f)
                lineTo(86.63f, 134f)
                horizontalLineToRelative(82.74f)
                lineToRelative(17.2f, 36.55f)
                arcTo(6f, 6f, 0f, false, false, 192f, 174f)
                arcToRelative(5.92f, 5.92f, 0f, false, false, 2.55f, -0.57f)
                arcToRelative(6f, 6f, 0f, false, false, 2.88f, -8f)
                lineToRelative(-64f, -136f)
                arcToRelative(6f, 6f, 0f, false, false, -10.86f, 0f)
                lineToRelative(-64f, 136f)
                arcTo(6f, 6f, 0f, false, false, 61.45f, 173.43f)
                close()
                moveTo(128f, 46.09f)
                lineTo(163.72f, 122f)
                horizontalLineTo(92.28f)
                close()
                moveTo(222f, 216f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 216f)
                close()
            }
        }.build()
        return _TextAUnderline!!
    }

@Suppress("ObjectPropertyName")
private var _TextAUnderline: ImageVector? = null
