package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentWord16: ImageVector
    get() {
        if (_DocumentWord16 != null) {
            return _DocumentWord16!!
        }
        _DocumentWord16 = ImageVector.Builder(
            name = "DocumentWord16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.57f, 7f)
                curveTo(8.36f, 7f, 9f, 7.64f, 9f, 8.43f)
                verticalLineToRelative(5.14f)
                curveTo(9f, 14.36f, 8.36f, 15f, 7.57f, 15f)
                horizontalLineTo(2.43f)
                curveTo(1.64f, 15f, 1f, 14.36f, 1f, 13.57f)
                verticalLineTo(8.43f)
                curveTo(1f, 7.64f, 1.64f, 7f, 2.43f, 7f)
                horizontalLineToRelative(5.14f)
                close()
                moveTo(9.6f, 1f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(2.91f, 2.91f)
                curveToRelative(0.28f, 0.28f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9.5f)
                curveToRelative(0.22f, -0.3f, 0.38f, -0.63f, 0.45f, -1f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 4.5f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3.59f)
                close()
                moveTo(6.92f, 8.5f)
                lineToRelative(-0.62f, 3.3f)
                lineToRelative(-0.66f, -3.3f)
                horizontalLineToRelative(-1.3f)
                lineToRelative(-0.64f, 3.3f)
                lineToRelative(-0.64f, -3.3f)
                horizontalLineTo(2f)
                lineToRelative(1.04f, 5f)
                horizontalLineToRelative(1.3f)
                lineToRelative(0.66f, -3f)
                lineToRelative(0.64f, 3f)
                horizontalLineToRelative(1.28f)
                lineTo(8f, 8.5f)
                horizontalLineTo(6.92f)
                close()
                moveToRelative(3.08f, -4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.3f)
                lineTo(10f, 2.2f)
                verticalLineToRelative(2.3f)
                close()
            }
        }.build()
        return _DocumentWord16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentWord16: ImageVector? = null
