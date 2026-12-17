package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowFatLinesRight: ImageVector
    get() {
        if (_ArrowFatLinesRight != null) {
            return _ArrowFatLinesRight!!
        }
        _ArrowFatLinesRight = ImageVector.Builder(
            name = "ArrowFatLinesRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.24f, 123.76f)
                lineToRelative(-96f, -96f)
                arcTo(6f, 6f, 0f, false, false, 130f, 32f)
                verticalLineTo(74f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 10.24f, 4.24f)
                lineToRelative(96f, -96f)
                arcTo(6f, 6f, 0f, false, false, 236.24f, 123.76f)
                close()
                moveTo(142f, 209.51f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(110f)
                verticalLineTo(86f)
                horizontalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(46.49f)
                lineTo(223.51f, 128f)
                close()
                moveTo(46f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(32f, 0f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _ArrowFatLinesRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesRight: ImageVector? = null
