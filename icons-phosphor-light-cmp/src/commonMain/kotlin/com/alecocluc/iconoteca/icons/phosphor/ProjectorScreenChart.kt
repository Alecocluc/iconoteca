package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ProjectorScreenChart: ImageVector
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
                moveTo(90f, 144f)
                verticalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(38f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(24f)
                arcTo(6f, 6f, 0f, false, false, 128f, 150f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, false, 160f, 150f)
                close()
                moveToRelative(54f, -72f)
                verticalLineTo(178f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(134f)
                verticalLineToRelative(20.84f)
                arcToRelative(22f, 22f, 0f, true, true, -12f, 0f)
                verticalLineTo(190f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(42f)
                verticalLineTo(78f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, true, 26f, 64f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 40f, 34f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineTo(64f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                close()
                moveTo(128f, 222f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 222f)
                close()
                moveTo(40f, 66f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(64f)
                arcTo(2f, 2f, 0f, false, false, 40f, 66f)
                close()
                moveTo(202f, 78f)
                horizontalLineTo(54f)
                verticalLineTo(178f)
                horizontalLineTo(202f)
                close()
            }
        }.build()
        return _ProjectorScreenChart!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectorScreenChart: ImageVector? = null
