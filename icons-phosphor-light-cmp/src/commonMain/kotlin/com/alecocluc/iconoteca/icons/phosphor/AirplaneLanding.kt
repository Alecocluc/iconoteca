package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AirplaneLanding: ImageVector
    get() {
        if (_AirplaneLanding != null) {
            return _AirplaneLanding!!
        }
        _AirplaneLanding = ImageVector.Builder(
            name = "AirplaneLanding",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 216f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(240f)
                arcTo(6f, 6f, 0f, false, true, 246f, 216f)
                close()
                moveToRelative(-23.62f, -26.22f)
                lineTo(45.75f, 140.32f)
                arcTo(38.14f, 38.14f, 0f, false, true, 18f, 103.72f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 36.43f, 34.71f)
                lineToRelative(5.47f, 1.83f)
                arcToRelative(6f, 6f, 0f, false, true, 3.74f, 3.65f)
                lineToRelative(11f, 30.33f)
                lineTo(90f, 80f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, 18.43f, -13.29f)
                lineToRelative(5.47f, 1.83f)
                arcToRelative(6f, 6f, 0f, false, true, 3.63f, 3.37f)
                lineToRelative(22.88f, 54.53f)
                lineToRelative(61.77f, 17.27f)
                arcTo(38.09f, 38.09f, 0f, false, true, 230f, 148.32f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, -7.62f, 5.78f)
                close()
                moveTo(218f, 148.32f)
                arcToRelative(26.07f, 26.07f, 0f, false, false, -19f, -25f)
                lineToRelative(-64.58f, -18f)
                arcToRelative(6f, 6f, 0f, false, true, -3.91f, -3.46f)
                lineToRelative(-23f, -54.7f)
                lineToRelative(-2.89f, -1f)
                arcTo(2f, 2f, 0f, false, false, 102f, 48f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, -7.64f, 5.77f)
                lineToRelative(-44f, -12.54f)
                arcToRelative(6f, 6f, 0f, false, true, -4f, -3.73f)
                lineTo(35.34f, 47f)
                lineToRelative(-2.71f, -0.9f)
                arcTo(1.91f, 1.91f, 0f, false, false, 32f, 46f)
                arcToRelative(2f, 2f, 0f, false, false, -1.16f, 0.38f)
                arcTo(2f, 2f, 0f, false, false, 30f, 48f)
                verticalLineToRelative(55.72f)
                arcToRelative(26.09f, 26.09f, 0f, false, false, 19f, 25f)
                lineToRelative(169f, 47.33f)
                close()
            }
        }.build()
        return _AirplaneLanding!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneLanding: ImageVector? = null
