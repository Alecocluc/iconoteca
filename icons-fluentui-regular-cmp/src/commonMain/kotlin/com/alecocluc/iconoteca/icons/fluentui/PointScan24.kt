package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PointScan24: ImageVector
    get() {
        if (_PointScan24 != null) {
            return _PointScan24!!
        }
        _PointScan24 = ImageVector.Builder(
            name = "PointScan24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 2f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(4.8f)
                arcTo(6.25f, 6.25f, 0f, false, true, 16.46f, 13f)
                horizontalLineToRelative(4.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(16.45f)
                arcTo(6.25f, 6.25f, 0f, false, true, 11f, 19.96f)
                verticalLineToRelative(1.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(19.95f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -5.46f, -5.45f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(4.05f)
                arcTo(6.25f, 6.25f, 0f, false, true, 9.5f, 7.54f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(9.5f, 14.5f)
                horizontalLineTo(5.56f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 3.94f, 3.94f)
                verticalLineTo(14.5f)
                close()
                moveToRelative(5.44f, 0f)
                horizontalLineTo(11f)
                verticalLineToRelative(3.94f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 3.94f, -3.94f)
                close()
                moveTo(9.5f, 9.06f)
                arcTo(4.75f, 4.75f, 0f, false, false, 5.56f, 13f)
                horizontalLineTo(9.5f)
                verticalLineTo(9.06f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(3.94f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -3.72f, -3.9f)
                lineTo(11f, 9.06f)
                close()
            }
        }.build()
        return _PointScan24!!
    }

@Suppress("ObjectPropertyName")
private var _PointScan24: ImageVector? = null
