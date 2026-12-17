package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentWord24: ImageVector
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
                moveToRelative(2.17f, -9f)
                arcToRelative(2f, 2f, 0f, false, true, 1.42f, 0.59f)
                lineTo(19.4f, 8.4f)
                arcTo(2f, 2f, 0f, false, true, 20f, 9.83f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-5.77f)
                curveToRelative(0.37f, -0.41f, 0.63f, -0.93f, 0.73f, -1.5f)
                horizontalLineTo(18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(10f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.17f)
                close()
                moveTo(8.81f, 13.5f)
                lineToRelative(-0.75f, 3.96f)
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
                moveTo(13.5f, 8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.38f)
                lineTo(13.5f, 4.62f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _DocumentWord24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentWord24: ImageVector? = null
