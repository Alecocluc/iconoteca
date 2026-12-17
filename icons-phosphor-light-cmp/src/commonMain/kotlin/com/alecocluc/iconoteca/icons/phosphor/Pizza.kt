package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Pizza: ImageVector
    get() {
        if (_Pizza != null) {
            return _Pizza!!
        }
        _Pizza = ImageVector.Builder(
            name = "Pizza",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.6f, 63.47f)
                arcToRelative(13.91f, 13.91f, 0f, false, false, -6.35f, -8.67f)
                arcToRelative(199.48f, 199.48f, 0f, false, false, -206.5f, 0f)
                arcTo(14f, 14f, 0f, false, false, 20.05f, 74f)
                lineToRelative(96f, 157.27f)
                arcToRelative(14f, 14f, 0f, false, false, 24f, 0f)
                lineTo(236f, 74f)
                arcTo(13.81f, 13.81f, 0f, false, false, 237.6f, 63.47f)
                close()
                moveTo(61.07f, 118.2f)
                arcTo(26f, 26f, 0f, true, true, 87.17f, 161f)
                close()
                moveToRelative(91f, 70.32f)
                arcToRelative(26f, 26f, 0f, false, true, 26.91f, -44.1f)
                close()
                moveToRelative(33.2f, -54.4f)
                arcTo(37.65f, 37.65f, 0f, false, false, 168f, 130f)
                arcToRelative(38f, 38f, 0f, false, false, -22.25f, 68.8f)
                lineToRelative(-16f, 26.24f)
                arcToRelative(2f, 2f, 0f, false, true, -3.46f, 0f)
                lineTo(93.59f, 171.49f)
                arcTo(38f, 38f, 0f, true, false, 54.66f, 107.7f)
                lineTo(46.05f, 93.59f)
                arcToRelative(154.14f, 154.14f, 0f, false, true, 163.9f, 0f)
                close()
                moveToRelative(40.49f, -66.35f)
                lineTo(216.2f, 83.35f)
                arcToRelative(166.11f, 166.11f, 0f, false, false, -176.4f, 0f)
                lineTo(30.29f, 67.77f)
                horizontalLineToRelative(0f)
                arcToRelative(1.88f, 1.88f, 0f, false, true, -0.23f, -1.47f)
                arcTo(2f, 2f, 0f, false, true, 31f, 65.06f)
                arcToRelative(187.46f, 187.46f, 0f, false, true, 194f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 0.92f, 1.24f)
                arcTo(1.88f, 1.88f, 0f, false, true, 225.71f, 67.77f)
                close()
            }
        }.build()
        return _Pizza!!
    }

@Suppress("ObjectPropertyName")
private var _Pizza: ImageVector? = null
