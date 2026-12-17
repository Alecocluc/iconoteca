package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GooglePhotosLogo: ImageVector
    get() {
        if (_GooglePhotosLogo != null) {
            return _GooglePhotosLogo!!
        }
        _GooglePhotosLogo = ImageVector.Builder(
            name = "GooglePhotosLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 122f)
                horizontalLineTo(189.18f)
                arcTo(70f, 70f, 0f, false, false, 128f, 18f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(66.82f)
                arcTo(70f, 70f, 0f, false, false, 18f, 128f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(66.82f)
                arcTo(70f, 70f, 0f, false, false, 128f, 238f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(189.18f)
                arcTo(70f, 70f, 0f, false, false, 238f, 128f)
                arcTo(6f, 6f, 0f, false, false, 232f, 122f)
                close()
                moveTo(186f, 88f)
                arcToRelative(57.3f, 57.3f, 0f, false, true, -11f, 34f)
                horizontalLineTo(134f)
                verticalLineTo(30.31f)
                arcTo(58.08f, 58.08f, 0f, false, true, 186f, 88f)
                close()
                moveTo(88f, 70f)
                arcToRelative(57.3f, 57.3f, 0f, false, true, 34f, 11f)
                verticalLineToRelative(41f)
                horizontalLineTo(30.31f)
                arcTo(58.08f, 58.08f, 0f, false, true, 88f, 70f)
                close()
                moveTo(70f, 168f)
                arcToRelative(57.3f, 57.3f, 0f, false, true, 11f, -34f)
                horizontalLineToRelative(41f)
                verticalLineToRelative(91.69f)
                arcTo(58.08f, 58.08f, 0f, false, true, 70f, 168f)
                close()
                moveToRelative(98f, 18f)
                arcToRelative(57.3f, 57.3f, 0f, false, true, -34f, -11f)
                verticalLineTo(134f)
                horizontalLineToRelative(91.69f)
                arcTo(58.08f, 58.08f, 0f, false, true, 168f, 186f)
                close()
            }
        }.build()
        return _GooglePhotosLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePhotosLogo: ImageVector? = null
