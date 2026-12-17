package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LinkedinLogo: ImageVector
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
                moveTo(216f, 20f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 40f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 216f, 20f)
                close()
                moveToRelative(-4f, 192f)
                horizontalLineTo(44f)
                verticalLineTo(44f)
                horizontalLineTo(212f)
                close()
                moveTo(112f, 176f)
                verticalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, true, 21.43f, -7.41f)
                arcTo(40f, 40f, 0f, false, true, 192f, 152f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(96f, 124f)
                verticalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(68f, 80f)
                arcTo(16f, 16f, 0f, true, true, 84f, 96f)
                arcTo(16f, 16f, 0f, false, true, 68f, 80f)
                close()
            }
        }.build()
        return _LinkedinLogo!!
    }

@Suppress("ObjectPropertyName")
private var _LinkedinLogo: ImageVector? = null
