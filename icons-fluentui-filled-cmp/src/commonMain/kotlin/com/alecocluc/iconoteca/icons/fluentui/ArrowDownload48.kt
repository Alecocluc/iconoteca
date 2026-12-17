package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownload48: ImageVector
    get() {
        if (_ArrowDownload48 != null) {
            return _ArrowDownload48!!
        }
        _ArrowDownload48 = ImageVector.Builder(
            name = "ArrowDownload48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.5f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(25.38f)
                lineToRelative(-7.94f, -7.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 2.12f)
                lineToRelative(10.5f, 10.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(10.5f, -10.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, -2.12f)
                lineToRelative(-7.94f, 7.94f)
                verticalLineTo(6.5f)
                close()
                moveTo(10.5f, 40f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(27f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-27f)
                close()
            }
        }.build()
        return _ArrowDownload48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownload48: ImageVector? = null
