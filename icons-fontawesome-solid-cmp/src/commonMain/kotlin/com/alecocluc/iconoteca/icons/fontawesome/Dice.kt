package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Dice: ImageVector
    get() {
        if (_Dice != null) {
            return _Dice!!
        }
        _Dice = ImageVector.Builder(
            name = "Dice",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(141.4f, 2.3f)
                curveTo(103f, -8f, 63.5f, 14.8f, 53.3f, 53.2f)
                lineTo(2.5f, 242.7f)
                curveTo(-7.8f, 281.1f, 15f, 320.6f, 53.4f, 330.9f)
                lineToRelative(189.5f, 50.8f)
                curveToRelative(38.4f, 10.3f, 77.9f, -12.5f, 88.2f, -50.9f)
                lineToRelative(50.8f, -189.5f)
                curveToRelative(10.3f, -38.4f, -12.5f, -77.9f, -50.9f, -88.2f)
                lineTo(141.4f, 2.3f)
                close()
                moveToRelative(23f, 205.7f)
                arcToRelative(32f, 32f, 0f, true, true, 55.4f, -32f)
                arcToRelative(32f, 32f, 0f, true, true, -55.4f, 32f)
                close()
                moveTo(79.2f, 220.3f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 55.4f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -55.4f)
                close()
                moveToRelative(185f, 96.4f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -55.4f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 55.4f)
                close()
                moveToRelative(9f, -208.4f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 55.4f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -55.4f)
                close()
                moveToRelative(-121f, 14.4f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -55.4f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 55.4f)
                close()
                moveTo(418f, 192f)
                lineTo(377.4f, 343.2f)
                curveToRelative(-17.2f, 64f, -83f, 102f, -147f, 84.9f)
                lineToRelative(-38.3f, -10.3f)
                lineToRelative(0f, 30.2f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(192f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -192f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(418f, 192f)
                close()
            }
        }.build()
        return _Dice!!
    }

@Suppress("ObjectPropertyName")
private var _Dice: ImageVector? = null
