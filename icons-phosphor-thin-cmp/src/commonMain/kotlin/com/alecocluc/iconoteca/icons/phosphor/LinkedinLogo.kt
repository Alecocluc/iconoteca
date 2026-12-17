package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LinkedinLogo: ImageVector
    get() {
        if (_LinkedinLogo != null) {
            return _LinkedinLogo!!
        }
        _LinkedinLogo = ImageVector.Builder(
            name = "LinkedinLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 28f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 40f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 216f, 28f)
                close()
                moveToRelative(4f, 188f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(92f, 112f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(88f, 28f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(140f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(6.87f)
                arcTo(32f, 32f, 0f, false, true, 180f, 140f)
                close()
                moveTo(96f, 84f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 96f, 84f)
                close()
            }
        }.build()
        return _LinkedinLogo!!
    }

@Suppress("ObjectPropertyName")
private var _LinkedinLogo: ImageVector? = null
