package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ResetTv: ImageVector
    get() {
        if (_ResetTv != null) {
            return _ResetTv!!
        }
        _ResetTv = ImageVector.Builder(
            name = "ResetTv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 10f)
                horizontalLineToRelative(-9.01f)
                verticalLineTo(7f)
                lineTo(9f, 11f)
                lineToRelative(3.99f, 4f)
                verticalLineToRelative(-3f)
                horizontalLineTo(20f)
                verticalLineToRelative(5f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _ResetTv!!
    }

@Suppress("ObjectPropertyName")
private var _ResetTv: ImageVector? = null
