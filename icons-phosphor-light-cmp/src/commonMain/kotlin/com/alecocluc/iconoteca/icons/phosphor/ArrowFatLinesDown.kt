package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowFatLinesDown: ImageVector
    get() {
        if (_ArrowFatLinesDown != null) {
            return _ArrowFatLinesDown!!
        }
        _ArrowFatLinesDown = ImageVector.Builder(
            name = "ArrowFatLinesDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.54f, 133.7f)
                arcTo(6f, 6f, 0f, false, false, 224f, 130f)
                horizontalLineTo(182f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(26f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -4.24f, 10.24f)
                lineToRelative(96f, 96f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(96f, -96f)
                arcTo(6f, 6f, 0f, false, false, 229.54f, 133.7f)
                close()
                moveTo(128f, 223.51f)
                lineTo(46.49f, 142f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(110f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(33.51f)
                close()
                moveTo(74f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(80f)
                arcTo(6f, 6f, 0f, false, true, 74f, 40f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(80f)
                arcTo(6f, 6f, 0f, false, true, 74f, 72f)
                close()
            }
        }.build()
        return _ArrowFatLinesDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesDown: ImageVector? = null
