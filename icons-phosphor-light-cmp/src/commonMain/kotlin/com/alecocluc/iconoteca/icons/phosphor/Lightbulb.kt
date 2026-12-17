package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Lightbulb: ImageVector
    get() {
        if (_Lightbulb != null) {
            return _Lightbulb!!
        }
        _Lightbulb = ImageVector.Builder(
            name = "Lightbulb",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174f, 232f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(80f)
                arcTo(6f, 6f, 0f, false, true, 174f, 232f)
                close()
                moveToRelative(40f, -128f)
                arcToRelative(85.56f, 85.56f, 0f, false, true, -32.88f, 67.64f)
                arcTo(18.23f, 18.23f, 0f, false, false, 174f, 186f)
                verticalLineToRelative(6f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(96f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineToRelative(-6f)
                arcToRelative(18f, 18f, 0f, false, false, -7f, -14.23f)
                horizontalLineToRelative(0f)
                arcToRelative(85.59f, 85.59f, 0f, false, true, -33f, -67.24f)
                curveTo(41.74f, 57.91f, 79.39f, 19.12f, 125.93f, 18f)
                arcTo(86f, 86f, 0f, false, true, 214f, 104f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(74f, 74f, 0f, false, false, -75.79f, -74f)
                curveTo(86.17f, 31f, 53.78f, 64.34f, 54f, 104.42f)
                arcToRelative(73.67f, 73.67f, 0f, false, false, 28.4f, 57.87f)
                arcTo(29.92f, 29.92f, 0f, false, true, 94f, 186f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-6f)
                arcToRelative(30.18f, 30.18f, 0f, false, true, 11.7f, -23.78f)
                arcTo(73.59f, 73.59f, 0f, false, false, 202f, 104f)
                close()
                moveToRelative(-20.08f, -9f)
                arcTo(55.58f, 55.58f, 0f, false, false, 137f, 50.08f)
                arcToRelative(6f, 6f, 0f, true, false, -2f, 11.84f)
                curveTo(152.38f, 64.84f, 167.13f, 79.6f, 170.08f, 97f)
                arcToRelative(6f, 6f, 0f, false, false, 5.91f, 5f)
                arcToRelative(6.87f, 6.87f, 0f, false, false, 1f, -0.08f)
                arcTo(6f, 6f, 0f, false, false, 181.92f, 95f)
                close()
            }
        }.build()
        return _Lightbulb!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb: ImageVector? = null
