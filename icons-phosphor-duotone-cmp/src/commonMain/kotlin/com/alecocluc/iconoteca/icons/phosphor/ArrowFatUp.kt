package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowFatUp: ImageVector
    get() {
        if (_ArrowFatUp != null) {
            return _ArrowFatUp!!
        }
        _ArrowFatUp = ImageVector.Builder(
            name = "ArrowFatUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 120f)
                horizontalLineTo(176f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(120f)
                horizontalLineTo(32f)
                lineToRelative(96f, -96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 114.34f)
                lineToRelative(-96f, -96f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-96f, 96f)
                arcTo(8f, 8f, 0f, false, false, 32f, 128f)
                horizontalLineTo(72f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(128f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(176f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(88f)
                horizontalLineTo(88f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(51.31f)
                lineTo(128f, 35.31f)
                lineTo(204.69f, 112f)
                close()
            }
        }.build()
        return _ArrowFatUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatUp: ImageVector? = null
