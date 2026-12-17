package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SaveSearch20: ImageVector
    get() {
        if (_SaveSearch20 != null) {
            return _SaveSearch20!!
        }
        _SaveSearch20 = ImageVector.Builder(
            name = "SaveSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3.5f)
                curveTo(6f, 7.33f, 6.67f, 8f, 7.5f, 8f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(0.38f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(1.62f, 1.62f)
                arcTo(2f, 2f, 0f, false, true, 17f, 6.62f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9.33f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.33f, 0.67f)
                verticalLineTo(5f)
                close()
                moveToRelative(7.56f, 10.44f)
                lineTo(12.12f, 17f)
                horizontalLineTo(14f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3.26f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0.32f, 4.44f)
                close()
                moveTo(12f, 3f)
                horizontalLineTo(7f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(3f)
                close()
                moveToRelative(-2f, 10.5f)
                curveToRelative(0f, 0.79f, -0.26f, 1.51f, -0.7f, 2.1f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.6f, 16.3f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 1.4f, -2.8f)
                close()
                moveToRelative(-6f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                close()
            }
        }.build()
        return _SaveSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _SaveSearch20: ImageVector? = null
