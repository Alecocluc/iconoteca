package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PresentationChart: ImageVector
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
                moveTo(216f, 42f)
                horizontalLineTo(134f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(176f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(83.52f)
                lineTo(59.31f, 220.25f)
                arcToRelative(6f, 6f, 0f, false, false, 9.38f, 7.5f)
                lineTo(98.88f, 190f)
                horizontalLineToRelative(58.24f)
                lineToRelative(30.19f, 37.75f)
                arcToRelative(6f, 6f, 0f, false, false, 9.38f, -7.5f)
                lineTo(172.48f, 190f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveToRelative(2f, 134f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(102f, 120f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(32f, -16f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(32f, -16f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _PresentationChart!!
    }

@Suppress("ObjectPropertyName")
private var _PresentationChart: ImageVector? = null
