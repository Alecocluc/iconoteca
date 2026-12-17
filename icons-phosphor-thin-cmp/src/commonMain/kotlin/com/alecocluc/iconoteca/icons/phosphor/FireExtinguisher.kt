package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FireExtinguisher: ImageVector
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
            ) {
                moveTo(217.15f, 52.17f)
                lineToRelative(-70.34f, -21.1f)
                lineToRelative(39f, -19.49f)
                arcToRelative(4f, 4f, 0f, true, false, -3.58f, -7.16f)
                lineTo(135f, 28f)
                arcToRelative(76.07f, 76.07f, 0f, false, false, -75f, 76f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(172f)
                horizontalLineTo(92f)
                verticalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(104f)
                arcToRelative(44.06f, 44.06f, 0f, false, false, -40f, -43.81f)
                verticalLineTo(37.38f)
                lineToRelative(74.85f, 22.45f)
                arcTo(3.82f, 3.82f, 0f, false, false, 216f, 60f)
                arcToRelative(4f, 4f, 0f, false, false, 1.15f, -7.83f)
                close()
                moveTo(68f, 164f)
                verticalLineTo(104f)
                arcToRelative(68.08f, 68.08f, 0f, false, true, 64f, -67.87f)
                verticalLineTo(60.19f)
                arcTo(44.06f, 44.06f, 0f, false, false, 92f, 104f)
                verticalLineToRelative(60f)
                close()
                moveToRelative(100f, 72f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(172f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(60f)
                arcTo(4f, 4f, 0f, false, true, 168f, 236f)
                close()
                moveToRelative(4f, -132f)
                verticalLineToRelative(60f)
                horizontalLineTo(100f)
                verticalLineTo(104f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                close()
            }
        }.build()
        return _FireExtinguisher!!
    }

@Suppress("ObjectPropertyName")
private var _FireExtinguisher: ImageVector? = null
