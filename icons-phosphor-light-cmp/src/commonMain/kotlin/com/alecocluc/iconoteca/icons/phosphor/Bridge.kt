package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bridge: ImageVector
    get() {
        if (_Bridge != null) {
            return _Bridge!!
        }
        _Bridge = ImageVector.Builder(
            name = "Bridge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 162f)
                horizontalLineTo(198f)
                verticalLineTo(95.28f)
                arcToRelative(69.81f, 69.81f, 0f, false, false, 31.75f, 25.63f)
                arcToRelative(6f, 6f, 0f, true, false, 4.5f, -11.12f)
                arcTo(57.8f, 57.8f, 0f, false, true, 198f, 56f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                arcTo(58f, 58f, 0f, false, true, 70f, 56f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                arcToRelative(57.8f, 57.8f, 0f, false, true, -36.25f, 53.79f)
                arcToRelative(6f, 6f, 0f, true, false, 4.5f, 11.12f)
                arcTo(69.81f, 69.81f, 0f, false, false, 58f, 95.28f)
                verticalLineTo(162f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(58f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(174f)
                horizontalLineTo(186f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(174f)
                horizontalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-86f, -38.35f)
                verticalLineTo(162f)
                horizontalLineTo(110f)
                verticalLineTo(123.65f)
                arcToRelative(70.11f, 70.11f, 0f, false, false, 36f, 0f)
                close()
                moveTo(70f, 95.15f)
                arcToRelative(70.49f, 70.49f, 0f, false, false, 28f, 24.09f)
                verticalLineTo(162f)
                horizontalLineTo(70f)
                close()
                moveTo(158f, 162f)
                verticalLineTo(119.24f)
                arcToRelative(70.49f, 70.49f, 0f, false, false, 28f, -24.09f)
                verticalLineTo(162f)
                close()
            }
        }.build()
        return _Bridge!!
    }

@Suppress("ObjectPropertyName")
private var _Bridge: ImageVector? = null
