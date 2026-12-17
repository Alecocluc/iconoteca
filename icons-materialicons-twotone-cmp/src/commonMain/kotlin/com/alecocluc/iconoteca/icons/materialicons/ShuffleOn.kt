package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ShuffleOn: ImageVector
    get() {
        if (_ShuffleOn != null) {
            return _ShuffleOn!!
        }
        _ShuffleOn = ImageVector.Builder(
            name = "ShuffleOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 1f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(5.41f, 4f)
                lineToRelative(5.18f, 5.17f)
                lineToRelative(-1.42f, 1.41f)
                lineTo(4f, 5.41f)
                lineTo(5.41f, 4f)
                close()
                moveTo(20f, 20f)
                horizontalLineToRelative(-5.5f)
                lineToRelative(2.05f, -2.05f)
                lineToRelative(-3.13f, -3.13f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(3.13f, 3.13f)
                lineTo(20f, 14.5f)
                verticalLineTo(20f)
                close()
                moveToRelative(0f, -10.5f)
                lineToRelative(-2.04f, -2.04f)
                lineTo(5.41f, 20f)
                lineTo(4f, 18.59f)
                lineTo(16.54f, 6.04f)
                lineTo(14.5f, 4f)
                horizontalLineTo(20f)
                verticalLineToRelative(5.5f)
                close()
            }
        }.build()
        return _ShuffleOn!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleOn: ImageVector? = null
