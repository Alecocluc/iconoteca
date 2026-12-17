package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ProjectorScreenChart: ImageVector
    get() {
        if (_ProjectorScreenChart != null) {
            return _ProjectorScreenChart!!
        }
        _ProjectorScreenChart = ImageVector.Builder(
            name = "ProjectorScreenChart",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 144f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(36f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(24f)
                arcTo(4f, 4f, 0f, false, false, 128f, 148f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, false, 160f, 148f)
                close()
                moveToRelative(52f, -72f)
                verticalLineTo(180f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(132f)
                verticalLineToRelative(24.4f)
                arcToRelative(20f, 20f, 0f, true, true, -8f, 0f)
                verticalLineTo(188f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(44f)
                verticalLineTo(76f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 28f, 64f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 40f, 36f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                close()
                moveTo(128f, 220f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 220f)
                close()
                moveTo(40f, 68f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 40f, 68f)
                close()
                moveToRelative(164f, 8f)
                horizontalLineTo(52f)
                verticalLineTo(180f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _ProjectorScreenChart!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectorScreenChart: ImageVector? = null
