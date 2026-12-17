package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SuitcaseRolling: ImageVector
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
                moveTo(116f, 96f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(24f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                close()
                moveToRelative(72f, -32f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(180f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(228f)
                horizontalLineTo(100f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(228f)
                horizontalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 64f, 44f)
                horizontalLineTo(84f)
                verticalLineTo(28f)
                arcTo(28f, 28f, 0f, false, true, 112f, 0f)
                horizontalLineToRelative(32f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                verticalLineTo(44f)
                horizontalLineToRelative(20f)
                arcTo(20f, 20f, 0f, false, true, 212f, 64f)
                close()
                moveTo(108f, 44f)
                horizontalLineToRelative(40f)
                verticalLineTo(28f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                close()
                moveToRelative(80f, 24f)
                horizontalLineTo(68f)
                verticalLineTo(204f)
                horizontalLineTo(188f)
                close()
            }
        }.build()
        return _SuitcaseRolling!!
    }

@Suppress("ObjectPropertyName")
private var _SuitcaseRolling: ImageVector? = null
