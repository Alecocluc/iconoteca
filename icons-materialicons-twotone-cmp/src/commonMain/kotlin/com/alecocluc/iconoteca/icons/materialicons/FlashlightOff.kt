package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FlashlightOff: ImageVector
    get() {
        if (_FlashlightOff != null) {
            return _FlashlightOff!!
        }
        _FlashlightOff = ImageVector.Builder(
            name = "FlashlightOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16f, 7f)
                horizontalLineTo(9.83f)
                lineTo(14f, 11.17f)
                verticalLineToRelative(-0.77f)
                lineToRelative(2f, -3.01f)
                close()
                moveToRelative(-6f, 5.83f)
                verticalLineTo(20f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-3.17f)
                close()
                moveTo(16f, 5f)
                verticalLineTo(4f)
                horizontalLineTo(6.83f)
                lineToRelative(1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(8f, 10.83f)
                verticalLineTo(22f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-3.17f)
                lineToRelative(3.78f, 3.78f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(14f, 20f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-7.17f)
                lineToRelative(4f, 4f)
                verticalLineTo(20f)
                close()
                moveToRelative(2f, -16f)
                verticalLineToRelative(1f)
                horizontalLineTo(7.83f)
                lineToRelative(2f, 2f)
                horizontalLineTo(16f)
                verticalLineToRelative(0.39f)
                lineToRelative(-2f, 3.01f)
                verticalLineToRelative(0.77f)
                lineToRelative(2f, 2f)
                verticalLineTo(11f)
                lineToRelative(2f, -3f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.17f)
                lineToRelative(0.83f, 0.83f)
                close()
            }
        }.build()
        return _FlashlightOff!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOff: ImageVector? = null
