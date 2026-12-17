package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberCircleFive: ImageVector
    get() {
        if (_NumberCircleFive != null) {
            return _NumberCircleFive!!
        }
        _NumberCircleFive = ImageVector.Builder(
            name = "NumberCircleFive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveTo(118.78f, 88f)
                lineToRelative(-4.19f, 25.14f)
                arcTo(38.8f, 38.8f, 0f, false, true, 124f, 112f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                arcToRelative(35.54f, 35.54f, 0f, false, true, -25.71f, -10.4f)
                arcToRelative(8f, 8f, 0f, true, true, 11.42f, -11.2f)
                arcTo(19.73f, 19.73f, 0f, false, false, 124f, 168f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                arcToRelative(19.73f, 19.73f, 0f, false, false, -14.29f, 5.6f)
                arcToRelative(8f, 8f, 0f, false, true, -13.6f, -6.92f)
                lineToRelative(8f, -48f)
                arcTo(8f, 8f, 0f, false, true, 112f, 72f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _NumberCircleFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleFive: ImageVector? = null
