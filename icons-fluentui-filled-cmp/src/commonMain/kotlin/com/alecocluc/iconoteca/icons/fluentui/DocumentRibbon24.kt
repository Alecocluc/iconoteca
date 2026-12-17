package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentRibbon24: ImageVector
    get() {
        if (_DocumentRibbon24 != null) {
            return _DocumentRibbon24!!
        }
        _DocumentRibbon24 = ImageVector.Builder(
            name = "DocumentRibbon24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9f)
                verticalLineToRelative(-3.67f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -5f, -7.07f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(1.5f, 0.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5.5f)
                lineToRelative(-6f, -6f)
                close()
                moveTo(9f, 15.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(-6f, 3.74f)
                verticalLineToRelative(3.05f)
                curveToRelative(0f, 0.63f, 0.76f, 0.95f, 1.21f, 0.5f)
                lineTo(5.5f, 21.5f)
                lineToRelative(1.29f, 1.3f)
                arcTo(0.71f, 0.71f, 0f, false, false, 8f, 22.28f)
                verticalLineToRelative(-3.05f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -5f, 0f)
                close()
            }
        }.build()
        return _DocumentRibbon24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentRibbon24: ImageVector? = null
