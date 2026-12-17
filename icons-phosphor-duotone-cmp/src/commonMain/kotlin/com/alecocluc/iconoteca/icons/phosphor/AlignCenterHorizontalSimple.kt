package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AlignCenterHorizontalSimple: ImageVector
    get() {
        if (_AlignCenterHorizontalSimple != null) {
            return _AlignCenterHorizontalSimple!!
        }
        _AlignCenterHorizontalSimple = ImageVector.Builder(
            name = "AlignCenterHorizontalSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 80f)
                horizontalLineTo(136f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(80f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(176f)
                horizontalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(96f)
                arcTo(16f, 16f, 0f, false, false, 208f, 80f)
                close()
                moveToRelative(0f, 80f)
                horizontalLineTo(48f)
                verticalLineTo(96f)
                horizontalLineTo(208f)
                verticalLineToRelative(64f)
                close()
            }
        }.build()
        return _AlignCenterHorizontalSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterHorizontalSimple: ImageVector? = null
