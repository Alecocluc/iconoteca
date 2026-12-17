package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SuitcaseRolling: ImageVector
    get() {
        if (_SuitcaseRolling != null) {
            return _SuitcaseRolling!!
        }
        _SuitcaseRolling = ImageVector.Builder(
            name = "SuitcaseRolling",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 64f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(192f)
                arcTo(8f, 8f, 0f, false, true, 200f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 88f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(24f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 128f, 80f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 160f, 80f)
                close()
                moveToRelative(48f, -16f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(176f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(224f)
                horizontalLineTo(96f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(224f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 64f, 48f)
                horizontalLineTo(88f)
                verticalLineTo(24f)
                arcTo(24f, 24f, 0f, false, true, 112f, 0f)
                horizontalLineToRelative(32f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineTo(48f)
                horizontalLineToRelative(24f)
                arcTo(16f, 16f, 0f, false, true, 208f, 64f)
                close()
                moveTo(104f, 48f)
                horizontalLineToRelative(48f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                close()
                moveToRelative(88f, 160f)
                verticalLineTo(64f)
                horizontalLineTo(64f)
                verticalLineTo(208f)
                horizontalLineTo(192f)
                close()
            }
        }.build()
        return _SuitcaseRolling!!
    }

@Suppress("ObjectPropertyName")
private var _SuitcaseRolling: ImageVector? = null
