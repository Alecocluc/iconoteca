package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Van: ImageVector
    get() {
        if (_Van != null) {
            return _Van!!
        }
        _Van = ImageVector.Builder(
            name = "Van",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(254.07f, 114.79f)
                lineTo(208.53f, 61.73f)
                arcTo(16f, 16f, 0f, false, false, 196.26f, 56f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 72f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(49f)
                arcToRelative(32f, 32f, 0f, false, false, 62f, 0f)
                horizontalLineToRelative(50f)
                arcToRelative(32f, 32f, 0f, false, false, 62f, 0f)
                horizontalLineToRelative(17f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(120f)
                arcTo(8f, 8f, 0f, false, false, 254.07f, 114.79f)
                close()
                moveTo(32f, 112f)
                verticalLineTo(72f)
                horizontalLineTo(88f)
                verticalLineToRelative(40f)
                close()
                moveToRelative(48f, 96f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 80f, 208f)
                close()
                moveToRelative(80f, -96f)
                horizontalLineTo(104f)
                verticalLineTo(72f)
                horizontalLineToRelative(56f)
                close()
                moveToRelative(32f, 96f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 192f, 208f)
                close()
                moveToRelative(-16f, -96f)
                verticalLineTo(72f)
                horizontalLineToRelative(20.26f)
                lineToRelative(34.33f, 40f)
                close()
            }
        }.build()
        return _Van!!
    }

@Suppress("ObjectPropertyName")
private var _Van: ImageVector? = null
