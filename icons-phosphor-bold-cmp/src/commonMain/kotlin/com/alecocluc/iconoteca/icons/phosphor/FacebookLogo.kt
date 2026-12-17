package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FacebookLogo: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(12f, 191.13f)
                verticalLineTo(156f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(152f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, 36f)
                verticalLineToRelative(20f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(55.13f)
                arcToRelative(84f, 84f, 0f, true, true, 24f, 0f)
                close()
            }
        }.build()
        return _FacebookLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FacebookLogo: ImageVector? = null
