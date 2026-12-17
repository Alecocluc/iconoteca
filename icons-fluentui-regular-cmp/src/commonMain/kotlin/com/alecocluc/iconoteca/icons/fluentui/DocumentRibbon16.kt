package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentRibbon16: ImageVector
    get() {
        if (_DocumentRibbon16 != null) {
            return _DocumentRibbon16!!
        }
        _DocumentRibbon16 = ImageVector.Builder(
            name = "DocumentRibbon16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.13f)
                arcTo(4f, 4f, 0f, false, true, 4f, 5f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.5f)
                curveTo(8f, 5.33f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineTo(12f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.09f, 0f, 0.17f, -0.02f, 0.25f)
                horizontalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5.4f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineTo(9.65f, 1.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8.59f, 1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(6.8f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.2f)
                lineTo(11.8f, 5f)
                close()
                moveTo(7f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-1f, 3.46f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -4f, 0f)
                verticalLineToRelative(2.29f)
                curveToRelative(0f, 0.2f, 0.21f, 0.31f, 0.38f, 0.21f)
                lineTo(4f, 14f)
                lineToRelative(1.62f, 0.96f)
                curveToRelative(0.17f, 0.1f, 0.38f, -0.02f, 0.38f, -0.21f)
                verticalLineToRelative(-2.29f)
                close()
            }
        }.build()
        return _DocumentRibbon16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentRibbon16: ImageVector? = null
