package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.VolumeDown: ImageVector
    get() {
        if (_VolumeDown != null) {
            return _VolumeDown!!
        }
        _VolumeDown = ImageVector.Builder(
            name = "VolumeDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 13f)
                horizontalLineToRelative(2.83f)
                lineTo(12f, 15.17f)
                verticalLineTo(8.83f)
                lineTo(9.83f, 11f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 7.97f)
                verticalLineToRelative(8.05f)
                curveToRelative(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f)
                arcTo(4.5f, 4.5f, 0f, false, false, 16f, 7.97f)
                close()
                moveTo(5f, 9f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4f)
                lineToRelative(5f, 5f)
                verticalLineTo(4f)
                lineTo(9f, 9f)
                horizontalLineTo(5f)
                close()
                moveToRelative(7f, -0.17f)
                verticalLineToRelative(6.34f)
                lineTo(9.83f, 13f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2.83f)
                lineTo(12f, 8.83f)
                close()
            }
        }.build()
        return _VolumeDown!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeDown: ImageVector? = null
