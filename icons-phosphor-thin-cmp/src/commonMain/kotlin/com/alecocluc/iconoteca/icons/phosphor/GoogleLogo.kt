package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GoogleLogo: ImageVector
    get() {
        if (_GoogleLogo != null) {
            return _GoogleLogo!!
        }
        _GoogleLogo = ImageVector.Builder(
            name = "GoogleLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 128f)
                arcToRelative(92f, 92f, 0f, true, true, -21f, -58.55f)
                arcToRelative(4f, 4f, 0f, false, true, -6.17f, 5.1f)
                arcTo(84f, 84f, 0f, true, false, 211.91f, 132f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(88f)
                arcTo(4f, 4f, 0f, false, true, 220f, 128f)
                close()
            }
        }.build()
        return _GoogleLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleLogo: ImageVector? = null
