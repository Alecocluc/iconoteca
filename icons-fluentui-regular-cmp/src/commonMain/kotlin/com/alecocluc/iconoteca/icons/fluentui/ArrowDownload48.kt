package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownload48: ImageVector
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
                moveTo(25.25f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(26.48f)
                lineToRelative(-8.37f, -8.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(10.5f, 10.5f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(10.5f, -10.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-8.37f, 8.36f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(-14f, 34.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(25.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-25.5f)
                close()
            }
        }.build()
        return _ArrowDownload48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownload48: ImageVector? = null
