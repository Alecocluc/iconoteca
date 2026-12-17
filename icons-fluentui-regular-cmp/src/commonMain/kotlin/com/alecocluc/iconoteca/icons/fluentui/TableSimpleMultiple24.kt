package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleMultiple24: ImageVector
    get() {
        if (_TableSimpleMultiple24 != null) {
            return _TableSimpleMultiple24!!
        }
        _TableSimpleMultiple24 = ImageVector.Builder(
            name = "TableSimpleMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 5.25f)
                verticalLineToRelative(10.5f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(5.25f)
                curveTo(19f, 3.45f, 17.54f, 2f, 15.75f, 2f)
                horizontalLineTo(5.25f)
                close()
                moveTo(3.5f, 5.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(10f)
                verticalLineTo(10f)
                horizontalLineTo(3.5f)
                verticalLineTo(5.25f)
                close()
                moveToRelative(8f, 4.75f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(4.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-8f, 1.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(6f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(11.5f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(11.5f)
                verticalLineToRelative(-6f)
                close()
                moveTo(8.25f, 22f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, -2f)
                horizontalLineToRelative(1.78f)
                curveToRelative(0.31f, 0.3f, 0.74f, 0.5f, 1.22f, 0.5f)
                horizontalLineToRelative(8.25f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.48f, -0.19f, -0.9f, -0.5f, -1.22f)
                verticalLineTo(5.25f)
                curveToRelative(1.18f, 0.49f, 2f, 1.65f, 2f, 3f)
                verticalLineToRelative(8.25f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.5f, 5.5f)
                horizontalLineTo(8.25f)
                close()
            }
        }.build()
        return _TableSimpleMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleMultiple24: ImageVector? = null
