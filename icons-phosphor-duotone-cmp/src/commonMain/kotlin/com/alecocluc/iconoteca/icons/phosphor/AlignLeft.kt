package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AlignLeft: ImageVector
    get() {
        if (_AlignLeft != null) {
            return _AlignLeft!!
        }
        _AlignLeft = ImageVector.Builder(
            name = "AlignLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(72f, 104f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(80f)
                arcTo(8f, 8f, 0f, false, true, 72f, 104f)
                close()
                moveToRelative(144f, 40f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 216f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 136f)
                horizontalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(152f)
                arcTo(16f, 16f, 0f, false, false, 216f, 136f)
                close()
                moveToRelative(0f, 56f)
                horizontalLineTo(80f)
                verticalLineTo(152f)
                horizontalLineTo(216f)
                verticalLineToRelative(40f)
                close()
                moveTo(48f, 40f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(32f, 80f)
                horizontalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 64f, 64f)
                verticalLineToRelative(40f)
                arcTo(16f, 16f, 0f, false, false, 80f, 120f)
                close()
                moveToRelative(0f, -56f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(40f)
                horizontalLineTo(80f)
                close()
            }
        }.build()
        return _AlignLeft!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeft: ImageVector? = null
