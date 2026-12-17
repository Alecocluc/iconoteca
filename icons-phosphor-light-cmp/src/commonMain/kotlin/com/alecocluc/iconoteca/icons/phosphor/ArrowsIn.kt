package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsIn: ImageVector
    get() {
        if (_ArrowsIn != null) {
            return _ArrowsIn!!
        }
        _ArrowsIn = ImageVector.Builder(
            name = "ArrowsIn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(146f, 104f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(89.51f)
                lineToRelative(45.76f, -45.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(166.48f, 98f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(152f)
                arcTo(6f, 6f, 0f, false, true, 146f, 104f)
                close()
                moveToRelative(-42f, 42f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(89.52f)
                lineTo(43.76f, 203.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineTo(98f, 166.48f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(152f)
                arcTo(6f, 6f, 0f, false, false, 104f, 146f)
                close()
                moveToRelative(62.48f, 12f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(166.48f)
                lineToRelative(45.76f, 45.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(104f, 58f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(89.51f)
                lineTo(52.24f, 43.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(89.52f, 98f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(64f)
                arcTo(6f, 6f, 0f, false, false, 104f, 58f)
                close()
            }
        }.build()
        return _ArrowsIn!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsIn: ImageVector? = null
