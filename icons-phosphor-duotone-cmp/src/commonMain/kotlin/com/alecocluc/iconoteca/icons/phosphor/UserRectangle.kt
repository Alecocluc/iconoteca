package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UserRectangle: ImageVector
    get() {
        if (_UserRectangle != null) {
            return _UserRectangle!!
        }
        _UserRectangle = ImageVector.Builder(
            name = "UserRectangle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(195.9f)
                arcTo(72f, 72f, 0f, false, false, 128f, 160f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, -40f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                arcToRelative(72f, 72f, 0f, false, false, -67.9f, 48f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(96f, 120f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 32f)
                arcTo(32f, 32f, 0f, false, true, 96f, 120f)
                close()
                moveTo(72.57f, 200f)
                arcToRelative(64f, 64f, 0f, false, true, 110.86f, 0f)
                close()
                moveTo(216f, 200f)
                horizontalLineTo(201.33f)
                arcToRelative(80.14f, 80.14f, 0f, false, false, -43.69f, -42.28f)
                arcToRelative(48f, 48f, 0f, true, false, -59.28f, 0f)
                arcTo(80.14f, 80.14f, 0f, false, false, 54.67f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                verticalLineTo(200f)
                close()
            }
        }.build()
        return _UserRectangle!!
    }

@Suppress("ObjectPropertyName")
private var _UserRectangle: ImageVector? = null
