package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentWord16: ImageVector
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
                moveTo(9f, 4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(0.31f, -0.42f, 0.5f, -0.94f, 0.5f, -1.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 6f)
                horizontalLineTo(4f)
                verticalLineTo(2.5f)
                curveTo(4f, 1.67f, 4.67f, 1f, 5.5f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(-2.08f, 4f)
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
                moveTo(13.75f, 5f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(1.25f)
                lineTo(13.75f, 5f)
                close()
            }
        }.build()
        return _DocumentWord16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentWord16: ImageVector? = null
