package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PersonSimpleWalk: ImageVector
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
                moveTo(152f, 84f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                arcTo(36f, 36f, 0f, false, false, 152f, 84f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 152f, 36f)
                close()
                moveToRelative(68f, 112f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                curveToRelative(-37f, 0f, -55.27f, -18.47f, -70f, -33.3f)
                curveToRelative(-1.71f, -1.72f, -3.36f, -3.4f, -5f, -5f)
                lineToRelative(-8.63f, 19.85f)
                lineTo(159f, 166.23f)
                arcToRelative(12f, 12f, 0f, false, true, 5f, 9.77f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(182.17f)
                lineToRelative(-25.37f, -18.12f)
                lineTo(83f, 236.78f)
                arcToRelative(12f, 12f, 0f, true, true, -22f, -9.57f)
                lineToRelative(50.06f, -115.13f)
                quadToRelative(-10.64f, 0.75f, -25f, 8.4f)
                arcToRelative(159.78f, 159.78f, 0f, false, false, -29.83f, 21.23f)
                arcToRelative(12f, 12f, 0f, false, true, -16.43f, -17.5f)
                curveToRelative(2.61f, -2.45f, 64.36f, -59.67f, 104.09f, -25.18f)
                curveToRelative(3.94f, 3.42f, 7.64f, 7.16f, 11.22f, 10.78f)
                curveTo(168.43f, 123.28f, 181f, 136f, 208f, 136f)
                arcTo(12f, 12f, 0f, false, true, 220f, 148f)
                close()
            }
        }.build()
        return _PersonSimpleWalk!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleWalk: ImageVector? = null
