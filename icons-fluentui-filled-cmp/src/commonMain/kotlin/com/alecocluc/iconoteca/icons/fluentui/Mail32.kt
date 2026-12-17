package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mail32: ImageVector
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
                moveTo(2f, 9.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 9.3f)
                lineToRelative(-1.48f, 0.82f)
                lineTo(16f, 16.86f)
                lineTo(3.48f, 10.12f)
                lineTo(2f, 9.3f)
                close()
                moveToRelative(0f, 2.29f)
                verticalLineTo(22.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(11.59f)
                lineToRelative(-0.53f, 0.29f)
                lineToRelative(-13f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineToRelative(-13.02f, -7f)
                lineToRelative(-0.51f, -0.3f)
                close()
            }
        }.build()
        return _Mail32!!
    }

@Suppress("ObjectPropertyName")
private var _Mail32: ImageVector? = null
