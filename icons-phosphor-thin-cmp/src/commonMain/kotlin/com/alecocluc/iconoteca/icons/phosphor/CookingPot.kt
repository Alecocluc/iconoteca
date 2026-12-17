package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CookingPot: ImageVector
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
                moveTo(92f, 48f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(36f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, false, 128f, 52f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, false, 160f, 52f)
                close()
                moveToRelative(90.4f, 47.2f)
                lineTo(220f, 122f)
                verticalLineToRelative(62f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(64f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineTo(122f)
                lineTo(5.6f, 99.2f)
                arcToRelative(4f, 4f, 0f, false, true, 4.8f, -6.4f)
                lineTo(36f, 112f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, true, 48f, 76f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(24f)
                lineToRelative(25.6f, -19.2f)
                arcToRelative(4f, 4f, 0f, true, true, 4.8f, 6.4f)
                close()
                moveTo(212f, 88f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                close()
            }
        }.build()
        return _CookingPot!!
    }

@Suppress("ObjectPropertyName")
private var _CookingPot: ImageVector? = null
