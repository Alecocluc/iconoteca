package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wondersharefilmora: ImageVector
    get() {
        if (_Wondersharefilmora != null) {
            return _Wondersharefilmora!!
        }
        _Wondersharefilmora = ImageVector.Builder(
            name = "Wondersharefilmora",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.475f, 0f)
                arcTo(5.463f, 5.463f, 0f, false, false, 0f, 5.475f)
                verticalLineToRelative(13.05f)
                arcTo(5.463f, 5.463f, 0f, false, false, 5.475f, 24f)
                horizontalLineToRelative(13.05f)
                arcTo(5.463f, 5.463f, 0f, false, false, 24f, 18.525f)
                verticalLineTo(5.475f)
                arcTo(5.463f, 5.463f, 0f, false, false, 18.525f, 0f)
                horizontalLineTo(5.475f)
                close()
                moveToRelative(4.552f, 3.6f)
                lineToRelative(4.026f, 4.029f)
                lineToRelative(-4.617f, 4.623f)
                lineToRelative(-0.022f, -0.023f)
                arcToRelative(1.088f, 1.088f, 0f, false, false, -0.158f, -1.339f)
                lineTo(5.999f, 7.63f)
                lineToRelative(4.028f, -4.03f)
                close()
                moveTo(14.528f, 8f)
                lineToRelative(4.027f, 4.03f)
                lineToRelative(-8.528f, 8.536f)
                lineTo(6f, 16.536f)
                lineTo(14.528f, 8f)
                close()
            }
        }.build()
        return _Wondersharefilmora!!
    }

@Suppress("ObjectPropertyName")
private var _Wondersharefilmora: ImageVector? = null
