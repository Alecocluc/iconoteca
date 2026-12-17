package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Framework7: ImageVector
    get() {
        if (_Framework7 != null) {
            return _Framework7!!
        }
        _Framework7 = ImageVector.Builder(
            name = "Framework7",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 12f)
                arcToRelative(11.95f, 11.95f, 0f, false, true, 2.713f, -7.6f)
                horizontalLineToRelative(18.574f)
                lineTo(8.037f, 23.33f)
                curveTo(3.358f, 21.694f, 0f, 17.24f, 0f, 12f)
                close()
                moveToRelative(22.271f, -6.208f)
                arcTo(11.944f, 11.944f, 0f, false, true, 24f, 12f)
                curveToRelative(0f, 6.627f, -5.373f, 12f, -12f, 12f)
                curveToRelative(-0.794f, 0f, -1.57f, -0.077f, -2.32f, -0.224f)
                close()
                moveTo(4.295f, 2.8f)
                arcTo(11.952f, 11.952f, 0f, false, true, 12f, 0f)
                curveToRelative(2.933f, 0f, 5.62f, 1.052f, 7.705f, 2.8f)
                close()
            }
        }.build()
        return _Framework7!!
    }

@Suppress("ObjectPropertyName")
private var _Framework7: ImageVector? = null
