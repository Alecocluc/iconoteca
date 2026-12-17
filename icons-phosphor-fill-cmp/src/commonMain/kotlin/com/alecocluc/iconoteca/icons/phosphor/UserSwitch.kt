package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.UserSwitch: ImageVector
    get() {
        if (_UserSwitch != null) {
            return _UserSwitch!!
        }
        _UserSwitch = ImageVector.Builder(
            name = "UserSwitch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(84f, 120f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, 44f)
                arcTo(44f, 44f, 0f, false, true, 84f, 120f)
                close()
                moveToRelative(126.16f, 57.18f)
                arcToRelative(8.21f, 8.21f, 0f, false, false, -10.86f, 2.41f)
                arcToRelative(87.42f, 87.42f, 0f, false, true, -5.52f, 6.85f)
                arcTo(79.76f, 79.76f, 0f, false, false, 172f, 165.1f)
                arcToRelative(4f, 4f, 0f, false, false, -4.84f, 0.32f)
                arcToRelative(59.8f, 59.8f, 0f, false, true, -78.26f, 0f)
                arcTo(4f, 4f, 0f, false, false, 84f, 165.1f)
                arcToRelative(79.71f, 79.71f, 0f, false, false, -21.79f, 21.31f)
                arcTo(87.66f, 87.66f, 0f, false, true, 40.37f, 136f)
                horizontalLineToRelative(15.4f)
                arcToRelative(8.2f, 8.2f, 0f, false, false, 6.69f, -3.28f)
                arcToRelative(8f, 8f, 0f, false, false, -0.8f, -10.38f)
                lineToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -0.8f, 10.38f)
                arcTo(8.2f, 8.2f, 0f, false, false, 8.23f, 136f)
                horizontalLineTo(24.3f)
                arcToRelative(104f, 104f, 0f, false, false, 188.18f, 52.67f)
                arcTo(8f, 8f, 0f, false, false, 210.16f, 177.18f)
                close()
                moveToRelative(45.23f, -52.24f)
                arcTo(8f, 8f, 0f, false, false, 248f, 120f)
                horizontalLineTo(231.7f)
                arcTo(104f, 104f, 0f, false, false, 43.52f, 67.33f)
                arcToRelative(8f, 8f, 0f, false, false, 13f, 9.34f)
                arcTo(88f, 88f, 0f, false, true, 215.63f, 120f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(24f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(24f, -24f)
                arcTo(8f, 8f, 0f, false, false, 255.39f, 124.94f)
                close()
            }
        }.build()
        return _UserSwitch!!
    }

@Suppress("ObjectPropertyName")
private var _UserSwitch: ImageVector? = null
