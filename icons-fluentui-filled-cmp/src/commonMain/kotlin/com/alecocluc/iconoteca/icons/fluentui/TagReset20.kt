package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagReset20: ImageVector
    get() {
        if (_TagReset20 != null) {
            return _TagReset20!!
        }
        _TagReset20 = ImageVector.Builder(
            name = "TagReset20",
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
                lineToRelative(-0.15f, 0.15f)
                arcTo(5f, 5f, 0f, false, false, 15f, 10f)
                horizontalLineToRelative(-1.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.47f, -1.56f)
                lineToRelative(-2f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(1.2f, 1.2f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10f, 15f)
                arcToRelative(5f, 5f, 0f, false, false, 0.54f, 2.25f)
                arcToRelative(2f, 2f, 0f, false, true, -2.57f, -0.22f)
                lineToRelative(-4.95f, -4.95f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineTo(9.7f, 2.6f)
                arcTo(2f, 2f, 0f, false, true, 11.13f, 2f)
                lineToRelative(4.89f, 0.04f)
                close()
                moveTo(13f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(-0.15f, 3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(11.71f, 12f)
                horizontalLineTo(15f)
                arcToRelative(3f, 3f, 0f, true, true, -3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 4f, -4f)
                horizontalLineToRelative(-3.3f)
                lineToRelative(1.15f, -1.15f)
                close()
            }
        }.build()
        return _TagReset20!!
    }

@Suppress("ObjectPropertyName")
private var _TagReset20: ImageVector? = null
