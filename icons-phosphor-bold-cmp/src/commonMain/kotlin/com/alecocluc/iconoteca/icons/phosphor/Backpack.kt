package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Backpack: ImageVector
    get() {
        if (_Backpack != null) {
            return _Backpack!!
        }
        _Backpack = ImageVector.Builder(
            name = "Backpack",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 48.55f)
                verticalLineTo(36f)
                arcTo(28f, 28f, 0f, false, false, 144f, 8f)
                horizontalLineTo(112f)
                arcTo(28f, 28f, 0f, false, false, 84f, 36f)
                verticalLineTo(48.55f)
                arcTo(60.08f, 60.08f, 0f, false, false, 32f, 108f)
                verticalLineTo(220f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(204f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(108f)
                arcTo(60.08f, 60.08f, 0f, false, false, 172f, 48.55f)
                close()
                moveTo(112f, 32f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(48f)
                horizontalLineTo(108f)
                verticalLineTo(36f)
                arcTo(4f, 4f, 0f, false, true, 112f, 32f)
                close()
                moveToRelative(48f, 128f)
                horizontalLineTo(96f)
                verticalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(96f, 184f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(32f)
                horizontalLineTo(96f)
                close()
                moveToRelative(104f, 32f)
                horizontalLineTo(184f)
                verticalLineTo(152f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(100f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, 28f)
                verticalLineToRelative(64f)
                horizontalLineTo(56f)
                verticalLineTo(108f)
                arcTo(36f, 36f, 0f, false, true, 92f, 72f)
                horizontalLineToRelative(72f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                close()
                moveTo(160f, 100f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(108f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(40f)
                arcTo(12f, 12f, 0f, false, true, 160f, 100f)
                close()
            }
        }.build()
        return _Backpack!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack: ImageVector? = null
