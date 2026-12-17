package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LinkBreak: ImageVector
    get() {
        if (_LinkBreak != null) {
            return _LinkBreak!!
        }
        _LinkBreak = ImageVector.Builder(
            name = "LinkBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 64f)
                arcToRelative(34f, 34f, 0f, false, false, -48f, -0.05f)
                lineTo(132.34f, 76.14f)
                arcToRelative(6f, 6f, 0f, true, true, -8.68f, -8.28f)
                lineToRelative(11.71f, -12.28f)
                lineToRelative(0.1f, -0.11f)
                arcToRelative(46f, 46f, 0f, false, true, 65.06f, 65.06f)
                lineToRelative(-0.11f, 0.1f)
                lineToRelative(-12.28f, 11.71f)
                arcToRelative(6f, 6f, 0f, false, true, -8.28f, -8.68f)
                lineTo(192.09f, 112f)
                arcTo(34f, 34f, 0f, false, false, 192f, 64f)
                close()
                moveToRelative(-68.38f, 115.9f)
                lineTo(112f, 192.09f)
                arcTo(34f, 34f, 0f, false, true, 63.91f, 144f)
                lineToRelative(12.23f, -11.67f)
                arcToRelative(6f, 6f, 0f, true, false, -8.28f, -8.68f)
                lineTo(55.58f, 135.37f)
                lineToRelative(-0.11f, 0.1f)
                arcToRelative(46f, 46f, 0f, false, false, 65.06f, 65.06f)
                lineToRelative(0.1f, -0.11f)
                lineToRelative(11.71f, -12.28f)
                arcToRelative(6f, 6f, 0f, true, false, -8.68f, -8.28f)
                close()
                moveTo(208f, 154f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(48f, 102f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(112f, 76f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(184f)
                arcTo(6f, 6f, 0f, false, false, 160f, 178f)
                close()
                moveTo(96f, 78f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(72f)
                arcTo(6f, 6f, 0f, false, false, 96f, 78f)
                close()
            }
        }.build()
        return _LinkBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkBreak: ImageVector? = null
