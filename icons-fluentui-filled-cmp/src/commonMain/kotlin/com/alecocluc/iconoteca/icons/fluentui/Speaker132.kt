package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Speaker132: ImageVector
    get() {
        if (_Speaker132 != null) {
            return _Speaker132!!
        }
        _Speaker132 = ImageVector.Builder(
            name = "Speaker132",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.35f, 4.46f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.65f, 0.97f)
                verticalLineToRelative(21.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.65f, 0.97f)
                lineToRelative(-4.08f, -4.83f)
                arcTo(2f, 2f, 0f, false, false, 9.74f, 22f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-4f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(3.74f)
                arcToRelative(2f, 2f, 0f, false, false, 1.53f, -0.7f)
                lineToRelative(4.08f, -4.84f)
                close()
                moveToRelative(7.47f, 4.97f)
                arcToRelative(1f, 1f, 0f, true, false, -1.64f, 1.14f)
                arcTo(9.54f, 9.54f, 0f, false, true, 23.06f, 16f)
                curveToRelative(0f, 1.76f, -0.6f, 3.56f, -1.88f, 5.43f)
                arcToRelative(1f, 1f, 0f, false, false, 1.64f, 1.14f)
                arcTo(11.53f, 11.53f, 0f, false, false, 25.06f, 16f)
                curveToRelative(0f, -2.24f, -0.77f, -4.44f, -2.24f, -6.57f)
                close()
            }
        }.build()
        return _Speaker132!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker132: ImageVector? = null
