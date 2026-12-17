package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Gas24: ImageVector
    get() {
        if (_Gas24 != null) {
            return _Gas24!!
        }
        _Gas24 = ImageVector.Builder(
            name = "Gas24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.22f, 10.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineTo(12f, 12.94f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(13.06f, 14f)
                lineToRelative(0.47f, 0.47f)
                lineToRelative(2f, 2f)
                lineToRelative(0.25f, 0.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-0.25f, -0.25f)
                lineToRelative(-2f, -2f)
                lineToRelative(-0.47f, -0.47f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineTo(10.94f, 14f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(13.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.6f, 0.3f)
                lineTo(10.44f, 6f)
                horizontalLineTo(9f)
                verticalLineToRelative(-0.25f)
                curveTo(9f, 3.95f, 7.54f, 2.5f, 5.75f, 2.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(-0.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4f, 8.75f)
                verticalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 6.75f, 22f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 20f, 19.25f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.86f, -0.4f, -1.63f, -1.01f, -2.13f)
                lineTo(19f, 6.5f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4.5f)
                close()
                moveToRelative(3.75f, 4.01f)
                lineTo(17.25f, 6f)
                horizontalLineTo(12.3f)
                lineToRelative(1.83f, -2.5f)
                horizontalLineToRelative(3.37f)
                verticalLineToRelative(2.51f)
                close()
                moveTo(6.75f, 7.5f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _Gas24!!
    }

@Suppress("ObjectPropertyName")
private var _Gas24: ImageVector? = null
