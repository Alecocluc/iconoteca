package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentText48: ImageVector
    get() {
        if (_DocumentText48 != null) {
            return _DocumentText48!!
        }
        _DocumentText48 = ImageVector.Builder(
            name = "DocumentText48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 23f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-15.5f)
                close()
                moveTo(15f, 30.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-15.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(16.25f, 35f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-15.5f)
                close()
                moveTo(8f, 8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineToRelative(13.34f)
                curveToRelative(0.6f, 0f, 1.16f, 0.24f, 1.59f, 0.66f)
                lineToRelative(12.16f, 12.16f)
                curveToRelative(0.42f, 0.43f, 0.66f, 1f, 0.66f, 1.6f)
                verticalLineToRelative(21.33f)
                curveTo(40f, 42.1f, 38.1f, 44f, 35.75f, 44f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 39.75f)
                verticalLineTo(8.25f)
                close()
                moveToRelative(4.25f, -1.75f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(31.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(23.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(19f)
                horizontalLineToRelative(-9.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 24f, 15.25f)
                verticalLineTo(6.5f)
                horizontalLineTo(12.25f)
                close()
                moveToRelative(15.5f, 10f)
                horizontalLineToRelative(7.73f)
                lineTo(26.5f, 7.52f)
                verticalLineToRelative(7.73f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                close()
            }
        }.build()
        return _DocumentText48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentText48: ImageVector? = null
