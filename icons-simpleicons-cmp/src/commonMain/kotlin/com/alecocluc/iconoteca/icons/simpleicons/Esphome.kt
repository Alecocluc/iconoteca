package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Esphome: ImageVector
    get() {
        if (_Esphome != null) {
            return _Esphome!!
        }
        _Esphome = ImageVector.Builder(
            name = "Esphome",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.999f, 0.311f)
                curveToRelative(-0.384f, 0f, -0.769f, 0.146f, -1.06f, 0.437f)
                lineToRelative(-9.878f, 9.88f)
                curveTo(0.478f, 11.21f, 0f, 12.364f, 0f, 13.189f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.825f, 0.675f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5.899f)
                verticalLineTo(8.755f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.6f, -0.6f)
                horizontalLineToRelative(8f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.6f, 0.6f)
                verticalLineToRelative(2.4f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, 0.6f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(1.2f)
                horizontalLineToRelative(5f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.6f, 0.6f)
                verticalLineToRelative(2.4f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, 0.6f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(1.2f)
                horizontalLineToRelative(5f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.6f, 0.6f)
                verticalLineToRelative(2.4f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, 0.6f)
                horizontalLineToRelative(-5.6f)
                arcToRelative(0.6f, 0.6f, 0f, true, true, 0f, -1.2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1.2f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, -0.6f)
                verticalLineToRelative(-2.4f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.6f, -0.6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1.2f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, -0.6f)
                verticalLineToRelative(-2.4f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.6f, -0.6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1.2f)
                horizontalLineTo(8.6f)
                verticalLineToRelative(14.334f)
                horizontalLineToRelative(13.9f)
                curveToRelative(0.825f, 0f, 1.5f, -0.675f, 1.5f, -1.5f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.825f, -0.478f, -1.978f, -1.061f, -2.561f)
                lineToRelative(-9.88f, -9.88f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12f, 0.311f)
            }
        }.build()
        return _Esphome!!
    }

@Suppress("ObjectPropertyName")
private var _Esphome: ImageVector? = null
