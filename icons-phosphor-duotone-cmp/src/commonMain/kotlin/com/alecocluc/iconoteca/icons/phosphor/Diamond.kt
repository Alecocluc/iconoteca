package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Diamond: ImageVector
    get() {
        if (_Diamond != null) {
            return _Diamond!!
        }
        _Diamond = ImageVector.Builder(
            name = "Diamond",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(229.67f, 133.62f)
                lineToRelative(-96f, 96f)
                arcToRelative(7.94f, 7.94f, 0f, false, true, -11.24f, 0f)
                lineToRelative(-96f, -96f)
                arcToRelative(7.94f, 7.94f, 0f, false, true, 0f, -11.24f)
                lineToRelative(96.05f, -96f)
                arcToRelative(7.94f, 7.94f, 0f, false, true, 11.24f, 0f)
                lineToRelative(96f, 96.05f)
                arcTo(7.94f, 7.94f, 0f, false, true, 229.67f, 133.62f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.33f, 116.72f)
                lineTo(139.28f, 20.66f)
                arcToRelative(16f, 16f, 0f, false, false, -22.56f, 0f)
                lineToRelative(-96f, 96.06f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.56f)
                lineToRelative(96.05f, 96.06f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, false, 22.56f, 0f)
                lineToRelative(96.05f, -96.06f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -22.56f)
                close()
                moveTo(128f, 224f)
                horizontalLineToRelative(0f)
                lineTo(32f, 128f)
                lineTo(128f, 32f)
                lineTo(224f, 128f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null
