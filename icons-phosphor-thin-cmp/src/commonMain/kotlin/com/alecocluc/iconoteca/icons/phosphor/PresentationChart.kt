package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PresentationChart: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(132f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(87.68f)
                lineToRelative(-26.8f, 33.5f)
                arcToRelative(4f, 4f, 0f, true, false, 6.24f, 5f)
                lineTo(97.92f, 188f)
                horizontalLineToRelative(60.16f)
                lineToRelative(30.8f, 38.5f)
                arcToRelative(4f, 4f, 0f, false, false, 6.24f, -5f)
                lineTo(168.32f, 188f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveToRelative(4f, 132f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(100f, 120f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(32f, -16f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(32f, -16f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _PresentationChart!!
    }

@Suppress("ObjectPropertyName")
private var _PresentationChart: ImageVector? = null
