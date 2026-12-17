package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AlignCenterVerticalSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 120f)
                horizontalLineTo(176f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(96f)
                arcTo(16f, 16f, 0f, false, false, 80f, 48f)
                verticalLineToRelative(72f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(80f)
                verticalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-48f, 88f)
                horizontalLineTo(96f)
                verticalLineTo(48f)
                horizontalLineToRelative(64f)
                close()
            }
        }.build()
        return _AlignCenterVerticalSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterVerticalSimple: ImageVector? = null
