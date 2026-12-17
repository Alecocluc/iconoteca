package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Flutter: ImageVector
    get() {
        if (_Flutter != null) {
            return _Flutter!!
        }
        _Flutter = ImageVector.Builder(
            name = "Flutter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.314f, 0f)
                lineTo(2.3f, 12f)
                lineTo(6f, 15.7f)
                lineTo(21.684f, 0.013f)
                horizontalLineToRelative(-7.357f)
                close()
                moveToRelative(0.014f, 11.072f)
                lineTo(7.857f, 17.53f)
                lineToRelative(6.47f, 6.47f)
                horizontalLineTo(21.7f)
                lineToRelative(-6.46f, -6.468f)
                lineToRelative(6.46f, -6.46f)
                horizontalLineToRelative(-7.37f)
                close()
            }
        }.build()
        return _Flutter!!
    }

@Suppress("ObjectPropertyName")
private var _Flutter: ImageVector? = null
