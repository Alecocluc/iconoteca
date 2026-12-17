package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fortnite: ImageVector
    get() {
        if (_Fortnite != null) {
            return _Fortnite!!
        }
        _Fortnite = ImageVector.Builder(
            name = "Fortnite",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.767f, 14.171f)
                lineToRelative(0.097f, -5.05f)
                horizontalLineTo(12.4f)
                verticalLineTo(5.197f)
                horizontalLineToRelative(3.99f)
                lineTo(16.872f, 0f)
                horizontalLineTo(7.128f)
                verticalLineToRelative(24f)
                lineToRelative(5.271f, -0.985f)
                verticalLineTo(14.17f)
                close()
            }
        }.build()
        return _Fortnite!!
    }

@Suppress("ObjectPropertyName")
private var _Fortnite: ImageVector? = null
