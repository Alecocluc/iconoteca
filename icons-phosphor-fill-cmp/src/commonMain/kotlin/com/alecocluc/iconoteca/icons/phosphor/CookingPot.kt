package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CookingPot: ImageVector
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
                moveTo(88f, 48f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(40f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 128f, 56f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 160f, 56f)
                close()
                moveToRelative(94.4f, 35.2f)
                arcToRelative(8f, 8f, 0f, false, false, -11.2f, -1.6f)
                lineTo(224f, 104f)
                verticalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 88f)
                verticalLineToRelative(16f)
                lineTo(12.8f, 89.6f)
                arcToRelative(8f, 8f, 0f, false, false, -9.6f, 12.8f)
                lineTo(32f, 124f)
                verticalLineToRelative(60f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineTo(192f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(124f)
                lineToRelative(28.8f, -21.6f)
                arcTo(8f, 8f, 0f, false, false, 254.4f, 91.2f)
                close()
            }
        }.build()
        return _CookingPot!!
    }

@Suppress("ObjectPropertyName")
private var _CookingPot: ImageVector? = null
