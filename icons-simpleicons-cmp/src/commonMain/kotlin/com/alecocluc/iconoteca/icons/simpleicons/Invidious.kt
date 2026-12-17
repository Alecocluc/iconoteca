package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Invidious: ImageVector
    get() {
        if (_Invidious != null) {
            return _Invidious!!
        }
        _Invidious = ImageVector.Builder(
            name = "Invidious",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(0f, 0.742f)
                arcTo(11.257f, 11.257f, 0f, false, true, 23.258f, 12f)
                arcTo(11.257f, 11.257f, 0f, false, true, 12f, 23.258f)
                arcTo(11.257f, 11.257f, 0f, false, true, 0.742f, 12f)
                arcTo(11.257f, 11.257f, 0f, false, true, 12f, 0.742f)
                close()
                moveToRelative(-0.66f, 4.375f)
                arcToRelative(0.776f, 0.776f, 0f, false, false, -0.777f, 0.778f)
                arcToRelative(0.776f, 0.776f, 0f, false, false, 0.777f, 0.775f)
                arcToRelative(0.776f, 0.776f, 0f, false, false, 0.775f, -0.775f)
                arcToRelative(0.776f, 0.776f, 0f, false, false, -0.775f, -0.778f)
                close()
                moveToRelative(0.035f, 2.266f)
                lineToRelative(-0.523f, 1.853f)
                lineToRelative(-2.75f, 9.291f)
                horizontalLineToRelative(-0.713f)
                verticalLineToRelative(0.373f)
                horizontalLineToRelative(1.974f)
                verticalLineToRelative(-0.373f)
                horizontalLineToRelative(-0.875f)
                lineToRelative(2.606f, -8.806f)
                lineToRelative(4.6f, 9.174f)
                horizontalLineToRelative(1.429f)
                lineTo(11.375f, 7.383f)
                close()
            }
        }.build()
        return _Invidious!!
    }

@Suppress("ObjectPropertyName")
private var _Invidious: ImageVector? = null
