package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SuitcaseRolling: ImageVector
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
                moveTo(100f, 88f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(28f, -4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 128f, 84f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 160f, 84f)
                close()
                moveToRelative(44f, -20f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(172f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(220f)
                horizontalLineTo(92f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(220f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 64f, 52f)
                horizontalLineTo(92f)
                verticalLineTo(24f)
                arcTo(20f, 20f, 0f, false, true, 112f, 4f)
                horizontalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineTo(52f)
                horizontalLineToRelative(28f)
                arcTo(12f, 12f, 0f, false, true, 204f, 64f)
                close()
                moveTo(100f, 52f)
                horizontalLineToRelative(56f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                close()
                moveToRelative(96f, 12f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _SuitcaseRolling!!
    }

@Suppress("ObjectPropertyName")
private var _SuitcaseRolling: ImageVector? = null
