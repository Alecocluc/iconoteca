package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CookingPot: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 88f)
                verticalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(64f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 88f)
                close()
            }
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
                moveToRelative(92.8f, 46.4f)
                lineTo(224f, 124f)
                verticalLineToRelative(60f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(64f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(124f)
                lineTo(3.2f, 102.4f)
                arcToRelative(8f, 8f, 0f, false, true, 9.6f, -12.8f)
                lineTo(32f, 104f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, true, 48f, 72f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(16f)
                lineToRelative(19.2f, -14.4f)
                arcToRelative(8f, 8f, 0f, false, true, 9.6f, 12.8f)
                close()
                moveTo(208f, 88f)
                horizontalLineTo(48f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                close()
            }
        }.build()
        return _CookingPot!!
    }

@Suppress("ObjectPropertyName")
private var _CookingPot: ImageVector? = null
