package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Mail32: ImageVector
    get() {
        if (_Mail32 != null) {
            return _Mail32!!
        }
        _Mail32 = ImageVector.Builder(
            name = "Mail32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 5f)
                horizontalLineToRelative(19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 9.5f)
                verticalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                close()
                moveTo(29f, 10.2f)
                verticalLineToRelative(-0.7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 25.5f, 6f)
                horizontalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 9.5f)
                verticalLineToRelative(0.7f)
                lineToRelative(13f, 7.23f)
                lineToRelative(13f, -7.22f)
                close()
                moveTo(3f, 11.36f)
                verticalLineTo(22.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(11.35f)
                lineToRelative(-12.76f, 7.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(3f, 11.35f)
                close()
            }
        }.build()
        return _Mail32!!
    }

@Suppress("ObjectPropertyName")
private var _Mail32: ImageVector? = null
