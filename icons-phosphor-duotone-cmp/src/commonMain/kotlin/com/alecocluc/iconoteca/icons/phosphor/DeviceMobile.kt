package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DeviceMobile: ImageVector
    get() {
        if (_DeviceMobile != null) {
            return _DeviceMobile!!
        }
        _DeviceMobile = ImageVector.Builder(
            name = "DeviceMobile",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 56f)
                verticalLineTo(200f)
                horizontalLineTo(64f)
                verticalLineTo(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 16f)
                horizontalLineTo(80f)
                arcTo(24f, 24f, 0f, false, false, 56f, 40f)
                verticalLineTo(216f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(40f)
                arcTo(24f, 24f, 0f, false, false, 176f, 16f)
                close()
                moveTo(72f, 64f)
                horizontalLineTo(184f)
                verticalLineTo(192f)
                horizontalLineTo(72f)
                close()
                moveToRelative(8f, -32f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineTo(72f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, true, 80f, 32f)
                close()
                moveToRelative(96f, 192f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineToRelative(-8f)
                horizontalLineTo(184f)
                verticalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 176f, 224f)
                close()
            }
        }.build()
        return _DeviceMobile!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMobile: ImageVector? = null
