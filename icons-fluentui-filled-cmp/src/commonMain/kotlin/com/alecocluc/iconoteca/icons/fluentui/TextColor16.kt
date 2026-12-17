package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextColor16: ImageVector
    get() {
        if (_TextColor16 != null) {
            return _TextColor16!!
        }
        _TextColor16 = ImageVector.Builder(
            name = "TextColor16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 10f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(9f)
                close()
                moveTo(8f, 0.5f)
                curveToRelative(0.3f, 0f, 0.57f, 0.18f, 0.69f, 0.45f)
                lineToRelative(3f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, 0.6f)
                lineTo(9.65f, 7f)
                horizontalLineToRelative(-3.3f)
                lineTo(5.7f, 8.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.6f)
                lineToRelative(3f, -7f)
                lineToRelative(0.05f, -0.1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 0.5f)
                close()
                moveToRelative(-1f, 5f)
                horizontalLineToRelative(2f)
                lineTo(8f, 3.15f)
                lineTo(7f, 5.5f)
                close()
            }
        }.build()
        return _TextColor16!!
    }

@Suppress("ObjectPropertyName")
private var _TextColor16: ImageVector? = null
