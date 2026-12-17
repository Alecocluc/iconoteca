package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PhoneDisabled: ImageVector
    get() {
        if (_PhoneDisabled != null) {
            return _PhoneDisabled!!
        }
        _PhoneDisabled = ImageVector.Builder(
            name = "PhoneDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.52f, 17.35f)
                curveTo(11.39f, 19.83f, 7.36f, 21.22f, 3f, 20.97f)
                verticalLineToRelative(-5.51f)
                lineToRelative(5.27f, -0.61f)
                lineToRelative(2.52f, 2.52f)
                curveToRelative(0.81f, -0.41f, 1.58f, -0.9f, 2.3f, -1.45f)
                lineTo(1.39f, 4.22f)
                lineToRelative(1.42f, -1.41f)
                lineTo(21.19f, 21.2f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-5.26f, -5.26f)
                close()
                moveToRelative(1.39f, -4.24f)
                curveToRelative(0.56f, -0.73f, 1.05f, -1.51f, 1.47f, -2.33f)
                lineToRelative(-2.53f, -2.53f)
                lineToRelative(0.61f, -5.25f)
                horizontalLineToRelative(5.51f)
                curveToRelative(0.25f, 4.37f, -1.15f, 8.4f, -3.63f, 11.54f)
                lineToRelative(-1.43f, -1.43f)
                close()
            }
        }.build()
        return _PhoneDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDisabled: ImageVector? = null
