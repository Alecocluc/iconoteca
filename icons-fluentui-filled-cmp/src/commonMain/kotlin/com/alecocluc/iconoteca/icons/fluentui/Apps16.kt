package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Apps16: ImageVector
    get() {
        if (_Apps16 != null) {
            return _Apps16!!
        }
        _Apps16 = ImageVector.Builder(
            name = "Apps16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.81f, 2.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineTo(7.96f, 4.18f)
                arcTo(1.5f, 1.5f, 0f, false, false, 6.5f, 3f)
                horizontalLineToRelative(-3f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineToRelative(8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3.5f, 14f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.7f, -0.48f, -1.29f, -1.13f, -1.45f)
                lineToRelative(1.71f, -1.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.13f)
                lineToRelative(-1.77f, -1.77f)
                close()
                moveTo(8f, 6.42f)
                lineTo(9.58f, 8f)
                horizontalLineTo(8f)
                verticalLineTo(6.42f)
                close()
                moveTo(7f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.27f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                close()
                moveTo(3.2f, 12.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.21f, -0.4f)
                verticalLineTo(9f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.29f, -0.1f)
                close()
                moveTo(8f, 13f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _Apps16!!
    }

@Suppress("ObjectPropertyName")
private var _Apps16: ImageVector? = null
