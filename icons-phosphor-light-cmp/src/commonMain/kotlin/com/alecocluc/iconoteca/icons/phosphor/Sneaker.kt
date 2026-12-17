package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Sneaker: ImageVector
    get() {
        if (_Sneaker != null) {
            return _Sneaker!!
        }
        _Sneaker = ImageVector.Builder(
            name = "Sneaker",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 131f)
                lineToRelative(-60.73f, -20.24f)
                arcToRelative(26f, 26f, 0f, false, true, -15.51f, -14f)
                lineTo(128.51f, 42.31f)
                arcToRelative(14f, 14f, 0f, false, false, -17.57f, -7.47f)
                lineTo(35.22f, 62.37f)
                arcTo(14.05f, 14.05f, 0f, false, false, 26f, 75.53f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(240f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(167.06f)
                arcTo(38f, 38f, 0f, false, false, 228f, 131f)
                close()
                moveTo(39.32f, 73.65f)
                lineTo(115f, 46.12f)
                arcToRelative(1.81f, 1.81f, 0f, false, true, 0.68f, -0.12f)
                arcToRelative(2f, 2f, 0f, false, true, 1.79f, 1.11f)
                lineToRelative(8f, 18.68f)
                lineTo(102f, 74.36f)
                arcTo(6f, 6f, 0f, false, false, 104f, 86f)
                arcToRelative(5.92f, 5.92f, 0f, false, false, 2f, -0.37f)
                lineToRelative(24.18f, -8.79f)
                lineToRelative(6.31f, 14.76f)
                lineTo(118f, 98.36f)
                arcTo(6f, 6f, 0f, false, false, 120f, 110f)
                arcToRelative(6.15f, 6.15f, 0f, false, false, 2f, -0.36f)
                lineToRelative(19.26f, -7f)
                arcToRelative(38f, 38f, 0f, false, false, 10.57f, 13.21f)
                lineTo(134f, 122.36f)
                arcTo(6f, 6f, 0f, false, false, 136f, 134f)
                arcToRelative(6.15f, 6.15f, 0f, false, false, 2.05f, -0.36f)
                lineToRelative(28.64f, -10.42f)
                lineToRelative(57.53f, 19.18f)
                arcTo(25.94f, 25.94f, 0f, false, true, 241.49f, 162f)
                horizontalLineTo(38f)
                verticalLineTo(75.53f)
                arcTo(2f, 2f, 0f, false, true, 39.32f, 73.65f)
                close()
                moveTo(240f, 194f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(174f)
                horizontalLineTo(242f)
                verticalLineToRelative(18f)
                arcTo(2f, 2f, 0f, false, true, 240f, 194f)
                close()
            }
        }.build()
        return _Sneaker!!
    }

@Suppress("ObjectPropertyName")
private var _Sneaker: ImageVector? = null
