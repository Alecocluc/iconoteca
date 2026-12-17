package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CookingPot: ImageVector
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
                moveTo(76f, 40f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(52f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 128f, 52f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 168f, 52f)
                close()
                moveToRelative(83.2f, 53.6f)
                lineTo(224f, 126f)
                verticalLineToRelative(58f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                horizontalLineTo(68f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                verticalLineTo(126f)
                lineTo(4.8f, 105.6f)
                arcTo(12f, 12f, 0f, false, true, 19.2f, 86.4f)
                lineTo(32f, 96f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, true, 52f, 68f)
                horizontalLineTo(204f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineToRelative(8f)
                lineToRelative(12.8f, -9.6f)
                arcToRelative(12f, 12f, 0f, false, true, 14.4f, 19.2f)
                close()
                moveTo(200f, 92f)
                horizontalLineTo(56f)
                verticalLineToRelative(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(188f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                close()
            }
        }.build()
        return _CookingPot!!
    }

@Suppress("ObjectPropertyName")
private var _CookingPot: ImageVector? = null
