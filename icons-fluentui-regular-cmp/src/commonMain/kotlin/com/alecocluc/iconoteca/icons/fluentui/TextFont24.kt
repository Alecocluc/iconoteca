package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFont24: ImageVector
    get() {
        if (_TextFont24 != null) {
            return _TextFont24!!
        }
        _TextFont24 = ImageVector.Builder(
            name = "TextFont24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2f)
                curveToRelative(0.31f, 0f, 0.6f, 0.2f, 0.7f, 0.49f)
                lineToRelative(2.96f, 7.98f)
                verticalLineToRelative(0.04f)
                lineToRelative(0.23f, 0.6f)
                lineToRelative(-0.83f, 2.09f)
                lineToRelative(-0.62f, -1.7f)
                horizontalLineTo(4.56f)
                lineToRelative(-1.1f, 3.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.42f, -0.52f)
                lineToRelative(1.3f, -3.48f)
                verticalLineToRelative(-0.04f)
                lineTo(6.3f, 2.5f)
                curveToRelative(0.1f, -0.3f, 0.39f, -0.49f, 0.7f, -0.49f)
                close()
                moveToRelative(-1.88f, 8f)
                horizontalLineToRelative(3.76f)
                lineTo(7f, 4.91f)
                lineToRelative(-1.88f, 5.1f)
                close()
                moveToRelative(8.69f, -3.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.4f, 0f)
                lineToRelative(5.55f, 14.03f)
                horizontalLineToRelative(0.49f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(0.4f)
                lineToRelative(-1.2f, -3f)
                horizontalLineToRelative(-6.9f)
                lineToRelative(-1.2f, 3f)
                horizontalLineToRelative(0.4f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(0.49f)
                lineTo(13.8f, 6.47f)
                close()
                moveTo(17.36f, 16f)
                lineTo(14.5f, 8.79f)
                lineTo(11.64f, 16f)
                horizontalLineToRelative(5.72f)
                close()
            }
        }.build()
        return _TextFont24!!
    }

@Suppress("ObjectPropertyName")
private var _TextFont24: ImageVector? = null
