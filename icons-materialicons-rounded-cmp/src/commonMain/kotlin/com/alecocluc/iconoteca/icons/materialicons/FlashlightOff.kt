package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FlashlightOff: ImageVector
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
            ) {
                moveTo(18f, 5f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(8f)
                curveToRelative(-0.86f, 0f, -1.58f, 0.54f, -1.87f, 1.3f)
                lineTo(7.83f, 5f)
                horizontalLineTo(18f)
                close()
                moveToRelative(-2f, 6f)
                lineToRelative(2f, -3f)
                verticalLineTo(7f)
                horizontalLineTo(9.83f)
                lineTo(16f, 13.17f)
                close()
                moveTo(2.1f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(5.9f, 5.9f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-1.17f)
                lineToRelative(3.07f, 3.07f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
            }
        }.build()
        return _FlashlightOff!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOff: ImageVector? = null
