package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SwipeLeftAlt: ImageVector
    get() {
        if (_SwipeLeftAlt != null) {
            return _SwipeLeftAlt!!
        }
        _SwipeLeftAlt = ImageVector.Builder(
            name = "SwipeLeftAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 12f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.1f, 13f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, -2f)
                horizontalLineTo(5.83f)
                lineToRelative(1.59f, -1.59f)
                lineTo(6f, 8f)
                lineToRelative(-4f, 4f)
                lineToRelative(4f, 4f)
                lineToRelative(1.41f, -1.41f)
                lineTo(5.83f, 13f)
                horizontalLineToRelative(4.27f)
                close()
                moveToRelative(4.9f, 2f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                close()
            }
        }.build()
        return _SwipeLeftAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeLeftAlt: ImageVector? = null
