package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FireExtinguisher: ImageVector
    get() {
        if (_FireExtinguisher != null) {
            return _FireExtinguisher!!
        }
        _FireExtinguisher = ImageVector.Builder(
            name = "FireExtinguisher",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 168f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.3f, 48.34f)
                lineToRelative(-60.68f, -18.2f)
                lineToRelative(30f, -15f)
                arcTo(8f, 8f, 0f, false, false, 180.42f, 0.85f)
                lineTo(134f, 24.05f)
                arcToRelative(80.08f, 80.08f, 0f, false, false, -78f, 80f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(176f)
                horizontalLineTo(88f)
                verticalLineToRelative(56f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(104f)
                arcToRelative(48.07f, 48.07f, 0f, false, false, -40f, -47.32f)
                verticalLineTo(42.75f)
                lineToRelative(69.7f, 20.91f)
                arcToRelative(8f, 8f, 0f, true, false, 4.6f, -15.32f)
                close()
                moveTo(88f, 104f)
                verticalLineToRelative(56f)
                horizontalLineTo(72f)
                verticalLineTo(104f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, 56f, -63.48f)
                verticalLineTo(56.68f)
                arcTo(48.07f, 48.07f, 0f, false, false, 88f, 104f)
                close()
                moveToRelative(80f, 128f)
                horizontalLineTo(104f)
                verticalLineTo(176f)
                horizontalLineToRelative(64f)
                close()
                moveToRelative(0f, -128f)
                verticalLineToRelative(56f)
                horizontalLineTo(104f)
                verticalLineTo(104f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                close()
            }
        }.build()
        return _FireExtinguisher!!
    }

@Suppress("ObjectPropertyName")
private var _FireExtinguisher: ImageVector? = null
