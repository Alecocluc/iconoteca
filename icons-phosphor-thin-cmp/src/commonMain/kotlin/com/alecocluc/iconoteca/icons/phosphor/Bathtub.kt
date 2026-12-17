package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bathtub: ImageVector
    get() {
        if (_Bathtub != null) {
            return _Bathtub!!
        }
        _Bathtub = ImageVector.Builder(
            name = "Bathtub",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 100f)
                horizontalLineTo(204f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(4f)
                horizontalLineTo(60f)
                verticalLineTo(52f)
                arcTo(16f, 16f, 0f, false, true, 76f, 36f)
                arcTo(16.49f, 16.49f, 0f, false, true, 92.08f, 48.8f)
                arcToRelative(4f, 4f, 0f, true, false, 7.84f, -1.6f)
                arcTo(24.32f, 24.32f, 0f, false, false, 76f, 28f)
                arcTo(24f, 24f, 0f, false, false, 52f, 52f)
                verticalLineToRelative(48f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(32f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, 52f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(196f)
                horizontalLineTo(180f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(196f)
                horizontalLineToRelative(4f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, -52f)
                verticalLineTo(112f)
                arcTo(12f, 12f, 0f, false, false, 232f, 100f)
                close()
                moveToRelative(-92f, 0f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(40f)
                horizontalLineTo(140f)
                close()
                moveToRelative(96f, 44f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, 44f)
                horizontalLineTo(64f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, -44f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(132f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(108f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Bathtub!!
    }

@Suppress("ObjectPropertyName")
private var _Bathtub: ImageVector? = null
