package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AlignCenterVerticalSimple: ImageVector
    get() {
        if (_AlignCenterVerticalSimple != null) {
            return _AlignCenterVerticalSimple!!
        }
        _AlignCenterVerticalSimple = ImageVector.Builder(
            name = "AlignCenterVerticalSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(176f)
                verticalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(80f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 96f, 32f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(72f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 216f, 128f)
                close()
            }
        }.build()
        return _AlignCenterVerticalSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterVerticalSimple: ImageVector? = null
