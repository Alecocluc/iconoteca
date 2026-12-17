package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextBold24: ImageVector
    get() {
        if (_TextBold24 != null) {
            return _TextBold24!!
        }
        _TextBold24 = ImageVector.Builder(
            name = "TextBold24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.94f, 4.44f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 4f)
                horizontalLineToRelative(4.38f)
                arcToRelative(4.64f, 4.64f, 0f, false, true, 3.75f, 7.3f)
                arcTo(4.7f, 4.7f, 0f, false, true, 18f, 15.13f)
                curveToRelative(0f, 3.11f, -2.7f, 4.88f, -4.88f, 4.88f)
                horizontalLineTo(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.4f, 0.15f, -0.78f, 0.44f, -1.06f)
                close()
                moveToRelative(2.56f, 5.81f)
                horizontalLineToRelative(2.88f)
                curveToRelative(0.9f, 0f, 1.62f, -0.76f, 1.62f, -1.62f)
                curveTo(14f, 7.76f, 13.28f, 7f, 12.38f, 7f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(3.25f)
                close()
                moveToRelative(0f, 3f)
                verticalLineTo(17f)
                horizontalLineToRelative(3.62f)
                curveToRelative(0.87f, 0f, 1.88f, -0.75f, 1.88f, -1.88f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, -1.88f, -1.87f)
                horizontalLineTo(9.5f)
                close()
            }
        }.build()
        return _TextBold24!!
    }

@Suppress("ObjectPropertyName")
private var _TextBold24: ImageVector? = null
