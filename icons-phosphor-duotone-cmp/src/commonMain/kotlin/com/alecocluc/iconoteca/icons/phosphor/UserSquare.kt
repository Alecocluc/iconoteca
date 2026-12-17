package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UserSquare: ImageVector
    get() {
        if (_UserSquare != null) {
            return _UserSquare!!
        }
        _UserSquare = ImageVector.Builder(
            name = "UserSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 208f, 40f)
                close()
                moveTo(57.78f, 216f)
                arcTo(72f, 72f, 0f, false, true, 128f, 160f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, -40f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                arcToRelative(72f, 72f, 0f, false, true, 70.22f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(96f, 120f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 32f)
                arcTo(32f, 32f, 0f, false, true, 96f, 120f)
                close()
                moveTo(68.67f, 208f)
                arcTo(64.45f, 64.45f, 0f, false, true, 87.8f, 182.2f)
                arcToRelative(64f, 64f, 0f, false, true, 80.4f, 0f)
                arcTo(64.45f, 64.45f, 0f, false, true, 187.33f, 208f)
                close()
                moveTo(208f, 208f)
                horizontalLineToRelative(-3.67f)
                arcToRelative(79.87f, 79.87f, 0f, false, false, -46.69f, -50.29f)
                arcToRelative(48f, 48f, 0f, true, false, -59.28f, 0f)
                arcTo(79.87f, 79.87f, 0f, false, false, 51.67f, 208f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                horizontalLineTo(208f)
                verticalLineTo(208f)
                close()
            }
        }.build()
        return _UserSquare!!
    }

@Suppress("ObjectPropertyName")
private var _UserSquare: ImageVector? = null
