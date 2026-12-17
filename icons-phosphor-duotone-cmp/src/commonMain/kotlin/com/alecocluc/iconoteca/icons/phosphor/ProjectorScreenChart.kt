package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ProjectorScreenChart: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 72f)
                verticalLineTo(184f)
                horizontalLineTo(48f)
                verticalLineTo(72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, 144f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(40f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(24f)
                arcTo(8f, 8f, 0f, false, false, 128f, 152f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, false, 160f, 152f)
                close()
                moveToRelative(56f, -72f)
                verticalLineToRelative(96f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                verticalLineToRelative(17.38f)
                arcToRelative(24f, 24f, 0f, true, true, -16f, 0f)
                verticalLineTo(192f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 24f, 64f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 40f, 32f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 216f, 80f)
                close()
                moveTo(136f, 232f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 136f, 232f)
                close()
                moveTo(40f, 64f)
                horizontalLineTo(216f)
                verticalLineTo(48f)
                horizontalLineTo(40f)
                close()
                moveTo(200f, 80f)
                horizontalLineTo(56f)
                verticalLineToRelative(96f)
                horizontalLineTo(200f)
                close()
            }
        }.build()
        return _ProjectorScreenChart!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectorScreenChart: ImageVector? = null
