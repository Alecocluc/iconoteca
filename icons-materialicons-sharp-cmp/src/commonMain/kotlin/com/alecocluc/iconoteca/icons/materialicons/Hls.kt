package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Hls: ImageVector
    get() {
        if (_Hls != null) {
            return _Hls!!
        }
        _Hls = ImageVector.Builder(
            name = "Hls",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 9f)
                horizontalLineTo(8f)
                verticalLineToRelative(6f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(15f)
                horizontalLineTo(3f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                close()
                moveToRelative(9f, 6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-3.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineTo(13f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(2f)
                close()
                moveTo(14f, 15f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(9f)
                horizontalLineTo(10f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _Hls!!
    }

@Suppress("ObjectPropertyName")
private var _Hls: ImageVector? = null
