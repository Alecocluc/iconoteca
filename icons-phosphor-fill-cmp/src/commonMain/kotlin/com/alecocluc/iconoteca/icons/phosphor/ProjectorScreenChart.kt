package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ProjectorScreenChart: ImageVector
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
                moveTo(232f, 64f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 48f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 40f, 80f)
                verticalLineToRelative(96f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(17.38f)
                arcToRelative(24f, 24f, 0f, true, false, 16f, 0f)
                verticalLineTo(192f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineToRelative(-8f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 232f, 64f)
                close()
                moveTo(104f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(24f, 96f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 128f, 240f)
                close()
                moveToRelative(8f, -96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(40f, 64f)
                verticalLineTo(48f)
                horizontalLineTo(216f)
                verticalLineTo(64f)
                horizontalLineTo(40f)
                close()
            }
        }.build()
        return _ProjectorScreenChart!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectorScreenChart: ImageVector? = null
