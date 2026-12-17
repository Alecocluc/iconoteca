package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShareScreenStop48: ImageVector
    get() {
        if (_ShareScreenStop48 != null) {
            return _ShareScreenStop48!!
        }
        _ShareScreenStop48 = ImageVector.Builder(
            name = "ShareScreenStop48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 8f)
                arcTo(4.75f, 4.75f, 0f, false, false, 4f, 12.75f)
                verticalLineToRelative(22.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 8.75f, 40f)
                horizontalLineToRelative(30.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 44f, 35.25f)
                verticalLineToRelative(-22.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 39.25f, 8f)
                horizontalLineTo(8.75f)
                close()
                moveToRelative(13.48f, 16f)
                lineToRelative(-5.86f, -5.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineTo(24f, 22.23f)
                lineToRelative(5.87f, -5.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineTo(25.77f, 24f)
                lineToRelative(5.86f, 5.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineTo(24f, 25.77f)
                lineToRelative(-5.87f, 5.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineTo(22.23f, 24f)
                close()
            }
        }.build()
        return _ShareScreenStop48!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenStop48: ImageVector? = null
