package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PhoneMissed: ImageVector
    get() {
        if (_PhoneMissed != null) {
            return _PhoneMissed!!
        }
        _PhoneMissed = ImageVector.Builder(
            name = "PhoneMissed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.32f, 16.67f)
                arcToRelative(16.413f, 16.413f, 0f, false, false, -11.31f, -4.51f)
                curveToRelative(-4.39f, 0f, -8.37f, 1.72f, -11.31f, 4.51f)
                lineToRelative(-0.69f, 0.69f)
                lineTo(3.65f, 21f)
                lineToRelative(3.93f, -2.72f)
                lineToRelative(-0.01f, -3.49f)
                curveToRelative(1.4f, -0.45f, 2.9f, -0.7f, 4.44f, -0.7f)
                curveToRelative(1.55f, 0f, 3.04f, 0.24f, 4.44f, 0.7f)
                lineToRelative(-0.01f, 3.49f)
                lineTo(20.37f, 21f)
                lineToRelative(3.64f, -3.64f)
                curveToRelative(0f, -0.01f, -0.52f, -0.52f, -0.69f, -0.69f)
                close()
                moveTo(7f, 6.43f)
                lineToRelative(4.94f, 4.94f)
                lineToRelative(7.07f, -7.07f)
                lineToRelative(-1.41f, -1.42f)
                lineToRelative(-5.66f, 5.66f)
                lineTo(8.4f, 5f)
                horizontalLineTo(11f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _PhoneMissed!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneMissed: ImageVector? = null
