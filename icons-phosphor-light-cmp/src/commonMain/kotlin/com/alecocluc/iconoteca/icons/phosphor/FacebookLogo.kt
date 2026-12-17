package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FacebookLogo: ImageVector
    get() {
        if (_FacebookLogo != null) {
            return _FacebookLogo!!
        }
        _FacebookLogo = ImageVector.Builder(
            name = "FacebookLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(6f, 191.8f)
                verticalLineTo(150f)
                horizontalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(112f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, -18f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(152f)
                arcToRelative(30f, 30f, 0f, false, false, -30f, 30f)
                verticalLineToRelative(26f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(67.8f)
                arcToRelative(90f, 90f, 0f, true, true, 12f, 0f)
                close()
            }
        }.build()
        return _FacebookLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FacebookLogo: ImageVector? = null
