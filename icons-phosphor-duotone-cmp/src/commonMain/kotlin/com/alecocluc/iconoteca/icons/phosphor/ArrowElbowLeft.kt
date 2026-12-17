package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowElbowLeft: ImageVector
    get() {
        if (_ArrowElbowLeft != null) {
            return _ArrowElbowLeft!!
        }
        _ArrowElbowLeft = ImageVector.Builder(
            name = "ArrowElbowLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(96f, 80f)
                lineTo(24f, 152f)
                verticalLineTo(80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 90.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(136f, 180.69f)
                lineTo(71.31f, 116f)
                lineToRelative(30.35f, -30.34f)
                arcTo(8f, 8f, 0f, false, false, 96f, 72f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineTo(60f, 127.31f)
                lineToRelative(70.34f, 70.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(96f, -96f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 90.34f)
                close()
                moveTo(32f, 132.69f)
                verticalLineTo(88f)
                horizontalLineTo(76.69f)
                close()
            }
        }.build()
        return _ArrowElbowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeft: ImageVector? = null
