package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentWord24: ImageVector
    get() {
        if (_DocumentWord24 != null) {
            return _DocumentWord24!!
        }
        _DocumentWord24 = ImageVector.Builder(
            name = "DocumentWord24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 11f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(2f, -3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-5.77f)
                curveToRelative(0.48f, -0.53f, 0.77f, -1.23f, 0.77f, -2f)
                verticalLineToRelative(-7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(-3.2f, 5.5f)
                lineToRelative(-0.74f, 3.96f)
                lineToRelative(-0.8f, -3.96f)
                horizontalLineTo(5.7f)
                lineToRelative(-0.76f, 3.96f)
                lineToRelative(-0.77f, -3.96f)
                horizontalLineTo(2.9f)
                lineToRelative(1.24f, 6f)
                horizontalLineTo(5.7f)
                lineToRelative(0.8f, -3.6f)
                lineToRelative(0.76f, 3.6f)
                horizontalLineToRelative(1.55f)
                lineToRelative(1.29f, -6f)
                horizontalLineTo(8.8f)
                close()
                moveToRelative(10.7f, -5f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.5f)
                lineToRelative(6f, 6f)
                close()
            }
        }.build()
        return _DocumentWord24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentWord24: ImageVector? = null
