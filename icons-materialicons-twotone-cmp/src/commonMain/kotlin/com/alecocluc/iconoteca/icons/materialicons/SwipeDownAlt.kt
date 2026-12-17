package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SwipeDownAlt: ImageVector
    get() {
        if (_SwipeDownAlt != null) {
            return _SwipeDownAlt!!
        }
        _SwipeDownAlt = ImageVector.Builder(
            name = "SwipeDownAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 9f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 13.9f)
                arcToRelative(5f, 5f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(4.27f)
                lineToRelative(-1.59f, -1.59f)
                lineTo(8f, 18f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(13f, 18.17f)
                verticalLineTo(13.9f)
                close()
                moveTo(15f, 9f)
                curveToRelative(0f, 1.66f, -1.34f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                close()
            }
        }.build()
        return _SwipeDownAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeDownAlt: ImageVector? = null
