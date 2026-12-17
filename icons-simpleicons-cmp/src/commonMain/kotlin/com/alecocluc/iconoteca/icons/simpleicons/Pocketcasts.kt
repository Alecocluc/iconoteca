package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pocketcasts: ImageVector
    get() {
        if (_Pocketcasts != null) {
            return _Pocketcasts!!
        }
        _Pocketcasts = ImageVector.Builder(
            name = "Pocketcasts",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.372f, 0f, 0f, 5.372f, 0f, 12f)
                curveToRelative(0f, 6.628f, 5.372f, 12f, 12f, 12f)
                curveToRelative(6.628f, 0f, 12f, -5.372f, 12f, -12f)
                curveTo(24f, 5.372f, 18.628f, 0f, 12f, 0f)
                close()
                moveTo(15.564f, 12f)
                curveToRelative(0f, -1.968f, -1.596f, -3.564f, -3.564f, -3.564f)
                curveToRelative(-1.968f, 0f, -3.564f, 1.595f, -3.564f, 3.564f)
                curveToRelative(0f, 1.968f, 1.595f, 3.564f, 3.564f, 3.564f)
                verticalLineTo(17.6f)
                curveToRelative(-3.093f, 0f, -5.6f, -2.507f, -5.6f, -5.6f)
                curveToRelative(0f, -3.093f, 2.507f, -5.6f, 5.6f, -5.6f)
                curveToRelative(3.093f, 0f, 5.6f, 2.507f, 5.6f, 5.6f)
                horizontalLineTo(15.564f)
                close()
                moveTo(19f, 12f)
                curveToRelative(0f, -3.866f, -3.134f, -7f, -7f, -7f)
                curveToRelative(-3.866f, 0f, -7f, 3.134f, -7f, 7f)
                curveToRelative(0f, 3.866f, 3.134f, 7f, 7f, 7f)
                verticalLineToRelative(2.333f)
                curveToRelative(-5.155f, 0f, -9.333f, -4.179f, -9.333f, -9.333f)
                curveToRelative(0f, -5.155f, 4.179f, -9.333f, 9.333f, -9.333f)
                curveToRelative(5.155f, 0f, 9.333f, 4.179f, 9.333f, 9.333f)
                horizontalLineTo(19f)
                close()
            }
        }.build()
        return _Pocketcasts!!
    }

@Suppress("ObjectPropertyName")
private var _Pocketcasts: ImageVector? = null
