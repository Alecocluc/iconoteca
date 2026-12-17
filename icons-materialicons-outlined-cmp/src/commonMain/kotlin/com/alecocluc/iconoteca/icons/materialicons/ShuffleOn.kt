package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ShuffleOn: ImageVector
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
                lineToRelative(-1.41f, 1.42f)
                lineTo(4f, 5.42f)
                lineTo(5.41f, 4f)
                close()
                moveTo(20f, 20f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2.61f)
                lineToRelative(-3.2f, -3.2f)
                lineToRelative(1.42f, -1.42f)
                lineToRelative(3.13f, 3.13f)
                lineToRelative(0.04f, 0.04f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(0f, -10f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7.42f)
                lineTo(5.41f, 20f)
                lineTo(4f, 18.59f)
                lineTo(16.58f, 6f)
                horizontalLineTo(14f)
                verticalLineTo(4f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _ShuffleOn!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleOn: ImageVector? = null
