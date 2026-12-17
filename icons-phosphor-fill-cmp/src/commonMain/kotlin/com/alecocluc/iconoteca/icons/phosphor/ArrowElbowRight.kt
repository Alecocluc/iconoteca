package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowElbowRight: ImageVector
    get() {
        if (_ArrowElbowRight != null) {
            return _ArrowElbowRight!!
        }
        _ArrowElbowRight = ImageVector.Builder(
            name = "ArrowElbowRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 80f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineTo(196f, 127.31f)
                lineToRelative(-70.34f, 70.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-96f, -96f)
                arcTo(8f, 8f, 0f, false, true, 29.66f, 90.34f)
                lineTo(120f, 180.69f)
                lineTo(184.69f, 116f)
                lineTo(154.34f, 85.66f)
                arcTo(8f, 8f, 0f, false, true, 160f, 72f)
                horizontalLineToRelative(72f)
                arcTo(8f, 8f, 0f, false, true, 240f, 80f)
                close()
            }
        }.build()
        return _ArrowElbowRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRight: ImageVector? = null
