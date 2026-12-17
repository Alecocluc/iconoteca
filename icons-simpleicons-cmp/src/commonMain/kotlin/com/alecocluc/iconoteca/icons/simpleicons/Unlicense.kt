package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Unlicense: ImageVector
    get() {
        if (_Unlicense != null) {
            return _Unlicense!!
        }
        _Unlicense = ImageVector.Builder(
            name = "Unlicense",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 12f)
                curveToRelative(0f, 6.627f, -5.373f, 12f, -12f, 12f)
                reflectiveCurveTo(0f, 18.627f, 0f, 12f)
                reflectiveCurveTo(5.373f, 0f, 12f, 0f)
                reflectiveCurveToRelative(12f, 5.373f, 12f, 12f)
                close()
                moveTo(12f, 2.449f)
                arcTo(9.551f, 9.551f, 0f, false, false, 2.449f, 12f)
                curveToRelative(0f, 2.09f, 0.672f, 4.024f, 1.811f, 5.597f)
                lineTo(17.597f, 4.26f)
                arcTo(9.508f, 9.508f, 0f, false, false, 12f, 2.449f)
                close()
                moveToRelative(0f, 19.102f)
                arcTo(9.551f, 9.551f, 0f, false, false, 21.551f, 12f)
                curveToRelative(0f, -2.09f, -0.672f, -4.024f, -1.811f, -5.597f)
                lineTo(6.403f, 19.74f)
                arcTo(9.508f, 9.508f, 0f, false, false, 12f, 21.551f)
                close()
                moveToRelative(0f, -2.816f)
                arcToRelative(6.704f, 6.704f, 0f, false, true, -3.34f, -0.885f)
                lineToRelative(2.32f, -2.32f)
                arcToRelative(3.674f, 3.674f, 0f, false, false, 4.388f, -2.06f)
                horizontalLineToRelative(3.206f)
                arcTo(6.737f, 6.737f, 0f, false, true, 12f, 18.734f)
                close()
                moveTo(5.265f, 12f)
                arcTo(6.735f, 6.735f, 0f, false, true, 15.34f, 6.15f)
                lineToRelative(-2.32f, 2.32f)
                arcToRelative(3.673f, 3.673f, 0f, false, false, -4.55f, 4.55f)
                lineToRelative(-2.32f, 2.32f)
                arcTo(6.704f, 6.704f, 0f, false, true, 5.265f, 12f)
                close()
                moveToRelative(13.28f, -1.592f)
                horizontalLineToRelative(-2.443f)
                lineTo(17.85f, 8.66f)
                curveToRelative(0.309f, 0.54f, 0.545f, 1.128f, 0.695f, 1.748f)
                close()
            }
        }.build()
        return _Unlicense!!
    }

@Suppress("ObjectPropertyName")
private var _Unlicense: ImageVector? = null
