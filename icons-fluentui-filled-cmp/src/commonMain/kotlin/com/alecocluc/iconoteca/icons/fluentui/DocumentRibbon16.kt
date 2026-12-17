package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentRibbon16: ImageVector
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
                moveTo(8f, 1f)
                verticalLineToRelative(3.5f)
                curveTo(8f, 5.33f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineTo(13f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(6.98f)
                lineToRelative(0.02f, -0.25f)
                verticalLineToRelative(-3.1f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -6.52f)
                verticalLineTo(2.5f)
                curveTo(3f, 1.67f, 3.67f, 1f, 4.5f, 1f)
                horizontalLineTo(8f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                lineTo(9f, 1.25f)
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
