package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PersonSimpleWalk: ImageVector
    get() {
        if (_PersonSimpleWalk != null) {
            return _PersonSimpleWalk!!
        }
        _PersonSimpleWalk = ImageVector.Builder(
            name = "PersonSimpleWalk",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 76f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 152f, 76f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 152f, 28f)
                close()
                moveToRelative(60f, 116f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                curveToRelative(-33.65f, 0f, -49.92f, -16.43f, -64.28f, -30.93f)
                curveToRelative(-3.52f, -3.57f, -6.86f, -6.93f, -10.34f, -10f)
                curveToRelative(-0.66f, -0.57f, -1.34f, -1.09f, -2f, -1.59f)
                lineToRelative(-16.86f, 38.77f)
                lineToRelative(39.84f, 28.45f)
                arcTo(4f, 4f, 0f, false, true, 156f, 176f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(178.06f)
                lineTo(111.23f, 151.8f)
                lineTo(75.67f, 233.59f)
                arcToRelative(4f, 4f, 0f, true, true, -7.34f, -3.19f)
                lineToRelative(55.93f, -128.62f)
                curveToRelative(-29.7f, -10.55f, -73f, 29.64f, -73.52f, 30.09f)
                arcTo(4f, 4f, 0f, true, true, 45.26f, 126f)
                arcTo(173.4f, 173.4f, 0f, false, true, 78.1f, 102.59f)
                curveToRelative(25.15f, -13.54f, 46.07f, -14.06f, 60.52f, -1.52f)
                curveToRelative(3.71f, 3.23f, 7.15f, 6.7f, 10.79f, 10.37f)
                curveToRelative(13.9f, 14f, 28.28f, 28.56f, 58.59f, 28.56f)
                arcTo(4f, 4f, 0f, false, true, 212f, 144f)
                close()
            }
        }.build()
        return _PersonSimpleWalk!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleWalk: ImageVector? = null
