package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GoogleLogo: ImageVector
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
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104f, 104f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 184f)
                arcTo(80f, 80f, 0f, true, true, 181.34f, 68.37f)
                arcToRelative(8f, 8f, 0f, false, true, -10.67f, 11.92f)
                arcTo(64f, 64f, 0f, true, false, 191.5f, 136f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcTo(80.09f, 80.09f, 0f, false, true, 128f, 208f)
                close()
            }
        }.build()
        return _GoogleLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleLogo: ImageVector? = null
