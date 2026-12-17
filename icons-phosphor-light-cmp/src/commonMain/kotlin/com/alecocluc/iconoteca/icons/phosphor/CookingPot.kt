package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CookingPot: ImageVector
    get() {
        if (_CookingPot != null) {
            return _CookingPot!!
        }
        _CookingPot = ImageVector.Builder(
            name = "CookingPot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(90f, 48f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(38f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(48f)
                arcTo(6f, 6f, 0f, false, false, 128f, 54f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(48f)
                arcTo(6f, 6f, 0f, false, false, 160f, 54f)
                close()
                moveToRelative(91.6f, 46.8f)
                lineTo(222f, 123f)
                verticalLineToRelative(61f)
                arcToRelative(30f, 30f, 0f, false, true, -30f, 30f)
                horizontalLineTo(64f)
                arcToRelative(30f, 30f, 0f, false, true, -30f, -30f)
                verticalLineTo(123f)
                lineTo(4.4f, 100.8f)
                arcToRelative(6f, 6f, 0f, false, true, 7.2f, -9.6f)
                lineTo(34f, 108f)
                verticalLineTo(88f)
                arcTo(14f, 14f, 0f, false, true, 48f, 74f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineToRelative(20f)
                lineToRelative(22.4f, -16.8f)
                arcToRelative(6f, 6f, 0f, false, true, 7.2f, 9.6f)
                close()
                moveTo(210f, 88f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(96f)
                arcToRelative(18f, 18f, 0f, false, false, 18f, 18f)
                horizontalLineTo(192f)
                arcToRelative(18f, 18f, 0f, false, false, 18f, -18f)
                close()
            }
        }.build()
        return _CookingPot!!
    }

@Suppress("ObjectPropertyName")
private var _CookingPot: ImageVector? = null
