package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonMail28: ImageVector
    get() {
        if (_PersonMail28 != null) {
            return _PersonMail28!!
        }
        _PersonMail28 = ImageVector.Builder(
            name = "PersonMail28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.17f, 26f)
                arcToRelative(3f, 3f, 0f, false, true, -0.17f, -1f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.77f, 0.29f, -1.47f, 0.76f, -2f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(3f, 23.43f, 7.21f, 26f, 13f, 26f)
                horizontalLineToRelative(0.17f)
                close()
                moveTo(19f, 8f)
                arcTo(6f, 6f, 0f, true, false, 7f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(-2.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(0.2f)
                lineToRelative(6.5f, 3.24f)
                lineTo(27f, 18.7f)
                verticalLineToRelative(-0.19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(27f, 19.8f)
                lineToRelative(-6.28f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.44f, 0f)
                lineTo(14f, 19.8f)
                verticalLineToRelative(4.69f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4.7f)
                close()
            }
        }.build()
        return _PersonMail28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonMail28: ImageVector? = null
