package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SwipeUpAlt: ImageVector
    get() {
        if (_SwipeUpAlt != null) {
            return _SwipeUpAlt!!
        }
        _SwipeUpAlt = ImageVector.Builder(
            name = "SwipeUpAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13f, 5.83f)
                lineToRelative(1.59f, 1.59f)
                lineTo(16f, 6f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                lineToRelative(1.41f, 1.41f)
                lineTo(11f, 5.83f)
                verticalLineToRelative(4.27f)
                arcToRelative(5f, 5f, 0f, true, false, 2f, 0f)
                verticalLineTo(5.83f)
                close()
                moveTo(12f, 18f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                close()
            }
        }.build()
        return _SwipeUpAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeUpAlt: ImageVector? = null
