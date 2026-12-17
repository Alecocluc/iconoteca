package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SelectAllOn16: ImageVector
    get() {
        if (_SelectAllOn16 != null) {
            return _SelectAllOn16!!
        }
        _SelectAllOn16 = ImageVector.Builder(
            name = "SelectAllOn16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 12f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(5.35f, 3.85f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(6.5f, 7.79f)
                lineToRelative(2.65f, -2.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
                moveTo(5f, 13f)
                curveToRelative(0.46f, 0.6f, 1.18f, 1f, 2f, 1f)
                horizontalLineToRelative(2.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 14f, 9.5f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineToRelative(5.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9.5f, 13f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _SelectAllOn16!!
    }

@Suppress("ObjectPropertyName")
private var _SelectAllOn16: ImageVector? = null
