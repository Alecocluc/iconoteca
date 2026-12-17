package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileDashed: ImageVector
    get() {
        if (_FileDashed != null) {
            return _FileDashed!!
        }
        _FileDashed = ImageVector.Builder(
            name = "FileDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(84f, 224f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(28f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, true, 84f, 224f)
                close()
                moveTo(220f, 88f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(104f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(44f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, 8.49f, 3.51f)
                lineToRelative(56f, 56f)
                arcTo(12f, 12f, 0f, false, true, 220f, 88f)
                close()
                moveToRelative(-60f, -8f)
                horizontalLineToRelative(23f)
                lineTo(160f, 57f)
                close()
                moveTo(80f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(208f, 164f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(36f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(8f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(176f)
                arcTo(12f, 12f, 0f, false, false, 208f, 164f)
                close()
                moveTo(48f, 156f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(40f)
                arcTo(12f, 12f, 0f, false, false, 48f, 156f)
                close()
                moveToRelative(104f, 56f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _FileDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FileDashed: ImageVector? = null
