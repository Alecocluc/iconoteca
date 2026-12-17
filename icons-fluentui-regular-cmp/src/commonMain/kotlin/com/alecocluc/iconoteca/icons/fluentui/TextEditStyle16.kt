package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextEditStyle16: ImageVector
    get() {
        if (_TextEditStyle16 != null) {
            return _TextEditStyle16!!
        }
        _TextEditStyle16 = ImageVector.Builder(
            name = "TextEditStyle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2f)
                curveToRelative(0.21f, 0f, 0.4f, 0.13f, 0.47f, 0.33f)
                lineToRelative(1.86f, 5.22f)
                lineToRelative(-0.78f, 0.78f)
                lineTo(6.08f, 7f)
                horizontalLineTo(3.92f)
                lineToRelative(-0.95f, 2.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.34f)
                lineToRelative(2.5f, -7f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 2f)
                close()
                moveToRelative(0.72f, 4f)
                lineTo(5f, 3.99f)
                lineTo(4.28f, 6f)
                horizontalLineToRelative(1.44f)
                close()
                moveToRelative(7.72f, -0.44f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -2.7f, 0f)
                lineToRelative(-4.67f, 4.66f)
                curveToRelative(-0.34f, 0.35f, -0.58f, 0.8f, -0.68f, 1.28f)
                lineToRelative(-0.38f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.59f, 0.6f)
                lineToRelative(1.9f, -0.4f)
                curveToRelative(0.49f, -0.09f, 0.93f, -0.33f, 1.28f, -0.67f)
                lineToRelative(4.66f, -4.66f)
                curveToRelative(0.75f, -0.75f, 0.75f, -1.96f, 0f, -2.7f)
                close()
                moveToRelative(-2f, 0.7f)
                arcToRelative(0.91f, 0.91f, 0f, true, true, 1.3f, 1.3f)
                lineToRelative(-4.67f, 4.66f)
                curveToRelative(-0.2f, 0.2f, -0.47f, 0.35f, -0.76f, 0.4f)
                lineToRelative(-1.17f, 0.24f)
                lineToRelative(0.23f, -1.17f)
                curveToRelative(0.06f, -0.29f, 0.2f, -0.55f, 0.41f, -0.76f)
                lineToRelative(4.66f, -4.66f)
                close()
            }
        }.build()
        return _TextEditStyle16!!
    }

@Suppress("ObjectPropertyName")
private var _TextEditStyle16: ImageVector? = null
