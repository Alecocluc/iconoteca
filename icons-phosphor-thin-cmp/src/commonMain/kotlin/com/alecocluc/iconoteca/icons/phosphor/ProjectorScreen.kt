package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ProjectorScreen: ImageVector
    get() {
        if (_ProjectorScreen != null) {
            return _ProjectorScreen!!
        }
        _ProjectorScreen = ImageVector.Builder(
            name = "ProjectorScreen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 76f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 48f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 40f, 76f)
                horizontalLineToRelative(4f)
                verticalLineTo(180f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(92f)
                verticalLineToRelative(24.4f)
                arcToRelative(20f, 20f, 0f, true, false, 8f, 0f)
                verticalLineTo(188f)
                horizontalLineToRelative(92f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(212f)
                verticalLineTo(76f)
                close()
                moveTo(140f, 232f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 232f)
                close()
                moveTo(36f, 64f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 64f)
                close()
                moveTo(204f, 180f)
                horizontalLineTo(52f)
                verticalLineTo(76f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _ProjectorScreen!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectorScreen: ImageVector? = null
