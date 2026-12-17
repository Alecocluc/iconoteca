package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSave20: ImageVector
    get() {
        if (_DocumentSave20 != null) {
            return _DocumentSave20!!
        }
        _DocumentSave20 = ImageVector.Builder(
            name = "DocumentSave20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-5.59f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.41f)
                lineTo(9f, 9.59f)
                arcTo(2f, 2f, 0f, false, false, 7.59f, 9f)
                horizontalLineTo(4f)
                verticalLineTo(3.5f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(11f, 2.25f)
                close()
                moveTo(2f, 10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2.41f)
                curveToRelative(0.1f, 0.05f, 0.2f, 0.12f, 0.3f, 0.2f)
                lineToRelative(1.4f, 1.42f)
                arcToRelative(1f, 1f, 0f, false, true, 0.3f, 0.7f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(6f, 5f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-4f, -5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _DocumentSave20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSave20: ImageVector? = null
