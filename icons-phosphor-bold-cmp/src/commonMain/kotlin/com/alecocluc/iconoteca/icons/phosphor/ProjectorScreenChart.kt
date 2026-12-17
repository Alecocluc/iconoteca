package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ProjectorScreenChart: ImageVector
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
                moveTo(104f, 128f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(24f, -16f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(124f)
                arcTo(12f, 12f, 0f, false, false, 128f, 112f)
                close()
                moveToRelative(36f, -4f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(120f)
                arcTo(12f, 12f, 0f, false, false, 164f, 108f)
                close()
                moveToRelative(56f, -16.4f)
                verticalLineTo(164f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(140f)
                verticalLineToRelative(23.22f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, 0f)
                verticalLineTo(188f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(4f)
                verticalLineTo(91.6f)
                arcTo(20f, 20f, 0f, false, true, 20f, 72f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 40f, 28f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineTo(72f)
                arcTo(20f, 20f, 0f, false, true, 220f, 91.6f)
                close()
                moveTo(44f, 68f)
                horizontalLineTo(212f)
                verticalLineTo(52f)
                horizontalLineTo(44f)
                close()
                moveToRelative(152f, 96f)
                verticalLineTo(92f)
                horizontalLineTo(60f)
                verticalLineToRelative(72f)
                close()
            }
        }.build()
        return _ProjectorScreenChart!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectorScreenChart: ImageVector? = null
