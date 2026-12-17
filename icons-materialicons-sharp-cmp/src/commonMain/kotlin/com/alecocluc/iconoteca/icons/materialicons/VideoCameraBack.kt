package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.VideoCameraBack: ImageVector
    get() {
        if (_VideoCameraBack != null) {
            return _VideoCameraBack!!
        }
        _VideoCameraBack = ImageVector.Builder(
            name = "VideoCameraBack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10.48f)
                verticalLineTo(4f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-6.48f)
                lineToRelative(4f, 3.98f)
                verticalLineToRelative(-11f)
                lineToRelative(-4f, 3.98f)
                close()
                moveTo(5f, 16f)
                lineToRelative(2.38f, -3.17f)
                lineTo(9f, 15f)
                lineToRelative(2.62f, -3.5f)
                lineTo(15f, 16f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _VideoCameraBack!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraBack: ImageVector? = null
