package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextMore20: ImageVector
    get() {
        if (_TextMore20 != null) {
            return _TextMore20!!
        }
        _TextMore20 = ImageVector.Builder(
            name = "TextMore20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 2f)
                curveToRelative(0.3f, 0f, 0.58f, 0.18f, 0.7f, 0.47f)
                lineTo(14.04f, 15f)
                arcToRelative(2.24f, 2.24f, 0f, false, false, -1.69f, -0.17f)
                lineToRelative(-0.95f, -2.34f)
                horizontalLineTo(5.08f)
                lineToRelative(-1.64f, 4.03f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.39f, -0.56f)
                lineToRelative(5.5f, -13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.7f, -0.47f)
                close()
                moveTo(13f, 15.75f)
                curveToRelative(0.63f, 0f, 1.15f, 0.46f, 1.24f, 1.07f)
                lineToRelative(0.01f, 0.18f)
                arcTo(1.25f, 1.25f, 0f, true, true, 13f, 15.75f)
                close()
                moveTo(5.7f, 11f)
                horizontalLineToRelative(5.1f)
                lineTo(8.25f, 4.74f)
                lineTo(5.7f, 11f)
                close()
                moveToRelative(4.55f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(17f, 18.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _TextMore20!!
    }

@Suppress("ObjectPropertyName")
private var _TextMore20: ImageVector? = null
