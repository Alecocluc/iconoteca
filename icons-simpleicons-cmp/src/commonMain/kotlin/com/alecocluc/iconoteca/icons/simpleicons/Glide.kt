package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Glide: ImageVector
    get() {
        if (_Glide != null) {
            return _Glide!!
        }
        _Glide = ImageVector.Builder(
            name = "Glide",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.8f, 17.52f)
                arcToRelative(6.72f, 6.72f, 0f, false, true, 6.72f, -6.72f)
                horizontalLineTo(24f)
                lineTo(10.8f, 24f)
                close()
                moveTo(0f, 13.2f)
                lineTo(13.2f, 0f)
                verticalLineToRelative(6.48f)
                arcToRelative(6.72f, 6.72f, 0f, false, true, -6.72f, 6.72f)
                close()
            }
        }.build()
        return _Glide!!
    }

@Suppress("ObjectPropertyName")
private var _Glide: ImageVector? = null
