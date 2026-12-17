package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PresentationChart: ImageVector
    get() {
        if (_PresentationChart != null) {
            return _PresentationChart!!
        }
        _PresentationChart = ImageVector.Builder(
            name = "PresentationChart",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(140f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(71f)
                lineToRelative(-16.4f, 20.5f)
                arcToRelative(12f, 12f, 0f, false, false, 18.74f, 15f)
                lineToRelative(28.4f, -35.5f)
                horizontalLineToRelative(52.46f)
                lineToRelative(28.4f, 35.5f)
                arcToRelative(12f, 12f, 0f, false, false, 18.74f, -15f)
                lineTo(185f, 196f)
                horizontalLineToRelative(31f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveToRelative(-4f, 136f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                close()
                moveTo(104f, 120f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(24f, -28f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(104f)
                arcTo(12f, 12f, 0f, false, true, 128f, 92f)
                close()
                moveToRelative(24f, 52f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _PresentationChart!!
    }

@Suppress("ObjectPropertyName")
private var _PresentationChart: ImageVector? = null
