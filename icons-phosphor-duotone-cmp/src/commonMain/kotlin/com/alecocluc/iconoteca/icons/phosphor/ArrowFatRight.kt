package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowFatRight: ImageVector
    get() {
        if (_ArrowFatRight != null) {
            return _ArrowFatRight!!
        }
        _ArrowFatRight = ImageVector.Builder(
            name = "ArrowFatRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(136f, 224f)
                verticalLineTo(176f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(88f)
                verticalLineTo(32f)
                lineToRelative(96f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 122.34f)
                lineToRelative(-96f, -96f)
                arcTo(8f, 8f, 0f, false, false, 128f, 32f)
                verticalLineTo(72f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(96f, -96f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 122.34f)
                close()
                moveTo(144f, 204.69f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(48f)
                verticalLineTo(88f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(51.31f)
                lineTo(220.69f, 128f)
                close()
            }
        }.build()
        return _ArrowFatRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatRight: ImageVector? = null
