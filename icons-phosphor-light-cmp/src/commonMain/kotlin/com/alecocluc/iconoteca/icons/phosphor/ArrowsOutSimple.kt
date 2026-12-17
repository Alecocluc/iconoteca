package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsOutSimple: ImageVector
    get() {
        if (_ArrowsOutSimple != null) {
            return _ArrowsOutSimple!!
        }
        _ArrowsOutSimple = ImageVector.Builder(
            name = "ArrowsOutSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 48f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(62.48f)
                lineToRelative(-53.76f, 53.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(193.52f, 54f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 214f, 48f)
                close()
                moveTo(107.76f, 139.76f)
                lineTo(54f, 193.52f)
                verticalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(62.48f)
                lineToRelative(53.76f, -53.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                close()
            }
        }.build()
        return _ArrowsOutSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutSimple: ImageVector? = null
