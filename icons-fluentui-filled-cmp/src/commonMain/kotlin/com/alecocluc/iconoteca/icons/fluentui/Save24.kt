package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Save24: ImageVector
    get() {
        if (_Save24 != null) {
            return _Save24!!
        }
        _Save24 = ImageVector.Builder(
            name = "Save24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                horizontalLineToRelative(-1f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 5.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5.75f, 21f)
                horizontalLineTo(6f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(0.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21f, 18.25f)
                verticalLineTo(8.29f)
                curveToRelative(0f, -0.87f, -0.34f, -1.7f, -0.95f, -2.3f)
                lineTo(18f, 3.95f)
                curveToRelative(-0.6f, -0.6f, -1.41f, -0.94f, -2.26f, -0.95f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(9f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(3f)
                close()
                moveToRelative(7.5f, 0f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(3f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(2.25f, 18f)
                verticalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _Save24!!
    }

@Suppress("ObjectPropertyName")
private var _Save24: ImageVector? = null
