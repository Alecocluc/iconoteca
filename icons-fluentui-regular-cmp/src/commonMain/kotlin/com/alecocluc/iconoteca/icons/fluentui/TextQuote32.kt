package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextQuote32: ImageVector
    get() {
        if (_TextQuote32 != null) {
            return _TextQuote32!!
        }
        _TextQuote32 = ImageVector.Builder(
            name = "TextQuote32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 14f, 9.5f)
                curveToRelative(0f, 5.45f, -1.56f, 9.27f, -3.16f, 11.73f)
                arcToRelative(15.2f, 15.2f, 0f, false, true, -2.96f, 3.36f)
                lineToRelative(-0.23f, 0.17f)
                lineToRelative(-0.08f, 0.06f)
                horizontalLineToRelative(-0.01f)
                verticalLineToRelative(0.01f)
                arcToRelative(1f, 1f, 0f, false, true, -1.12f, -1.66f)
                arcToRelative(3.34f, 3.34f, 0f, false, false, 0.2f, -0.15f)
                arcToRelative(13.21f, 13.21f, 0f, false, false, 2.52f, -2.88f)
                curveToRelative(1f, -1.54f, 2.02f, -3.73f, 2.52f, -6.7f)
                arcTo(4.5f, 4.5f, 0f, true, true, 9.5f, 5f)
                close()
                moveToRelative(13f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, true, 27f, 9.5f)
                curveToRelative(0f, 5.45f, -1.56f, 9.27f, -3.16f, 11.73f)
                arcToRelative(15.2f, 15.2f, 0f, false, true, -2.96f, 3.36f)
                lineToRelative(-0.23f, 0.17f)
                lineToRelative(-0.08f, 0.06f)
                horizontalLineToRelative(-0.01f)
                verticalLineToRelative(0.01f)
                arcToRelative(1f, 1f, 0f, false, true, -1.12f, -1.66f)
                arcToRelative(3.27f, 3.27f, 0f, false, false, 0.2f, -0.15f)
                arcToRelative(13.2f, 13.2f, 0f, false, false, 2.52f, -2.88f)
                curveToRelative(1f, -1.54f, 2.02f, -3.73f, 2.52f, -6.7f)
                arcTo(4.5f, 4.5f, 0f, true, true, 22.5f, 5f)
                close()
                moveToRelative(-13f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(13f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _TextQuote32!!
    }

@Suppress("ObjectPropertyName")
private var _TextQuote32: ImageVector? = null
