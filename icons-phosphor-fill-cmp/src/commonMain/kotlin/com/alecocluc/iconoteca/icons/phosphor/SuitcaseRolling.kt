package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SuitcaseRolling: ImageVector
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
            ) {
                moveTo(192f, 48f)
                horizontalLineTo(168f)
                verticalLineTo(24f)
                arcTo(24f, 24f, 0f, false, false, 144f, 0f)
                horizontalLineTo(112f)
                arcTo(24f, 24f, 0f, false, false, 88f, 24f)
                verticalLineTo(48f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 64f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(80f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(224f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(224f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 192f, 48f)
                close()
                moveTo(96f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(152f, 48f)
                horizontalLineTo(104f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveToRelative(24f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _SuitcaseRolling!!
    }

@Suppress("ObjectPropertyName")
private var _SuitcaseRolling: ImageVector? = null
