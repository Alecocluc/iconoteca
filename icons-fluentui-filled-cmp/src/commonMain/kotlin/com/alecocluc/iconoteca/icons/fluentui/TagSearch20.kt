package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagSearch20: ImageVector
    get() {
        if (_TagSearch20 != null) {
            return _TagSearch20!!
        }
        _TagSearch20 = ImageVector.Builder(
            name = "TagSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.02f, 2.04f)
                arcToRelative(2f, 2f, 0f, false, true, 1.99f, 2f)
                verticalLineToRelative(4.94f)
                arcToRelative(2f, 2f, 0f, false, true, -0.58f, 1.42f)
                lineToRelative(-0.36f, 0.36f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -6.31f, 6.3f)
                arcToRelative(2f, 2f, 0f, false, true, -2.8f, -0.03f)
                lineToRelative(-4.94f, -4.95f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineTo(9.7f, 2.6f)
                arcTo(2f, 2f, 0f, false, true, 11.13f, 2f)
                lineToRelative(4.89f, 0.04f)
                close()
                moveTo(13f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(3.3f, 9.6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(16.3f, 15.6f)
                close()
                moveToRelative(-0.3f, -2.1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
            }
        }.build()
        return _TagSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _TagSearch20: ImageVector? = null
