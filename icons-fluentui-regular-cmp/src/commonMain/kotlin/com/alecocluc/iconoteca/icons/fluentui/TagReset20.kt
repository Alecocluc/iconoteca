package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagReset20: ImageVector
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
                moveTo(15f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(9.7f, 2.58f)
                arcTo(2f, 2f, 0f, false, true, 11.13f, 2f)
                lineToRelative(4.89f, 0.03f)
                arcToRelative(2f, 2f, 0f, false, true, 1.99f, 2f)
                verticalLineToRelative(4.95f)
                arcToRelative(2f, 2f, 0f, false, true, -0.58f, 1.42f)
                lineToRelative(-0.15f, 0.15f)
                arcToRelative(5f, 5f, 0f, false, false, -1.03f, -0.4f)
                lineToRelative(0.47f, -0.46f)
                arcToRelative(1f, 1f, 0f, false, false, 0.3f, -0.7f)
                lineTo(17f, 4.02f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                lineTo(11.12f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.71f, 0.3f)
                lineTo(3.73f, 9.95f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.95f, 4.95f)
                arcToRelative(1f, 1f, 0f, false, false, 1.41f, 0f)
                lineToRelative(0.07f, -0.07f)
                arcToRelative(5f, 5f, 0f, false, false, 0.37f, 1f)
                arcToRelative(2f, 2f, 0f, false, true, -2.56f, -0.22f)
                lineToRelative(-4.95f, -4.95f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineTo(9.7f, 2.58f)
                close()
                moveToRelative(3.15f, 7.27f)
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
