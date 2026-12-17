package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagAdd16: ImageVector
    get() {
        if (_TagAdd16 != null) {
            return _TagAdd16!!
        }
        _TagAdd16 = ImageVector.Builder(
            name = "TagAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveTo(1.59f, 9.14f)
                arcToRelative(1.99f, 1.99f, 0f, false, true, 0f, -2.83f)
                lineTo(6.33f, 1.6f)
                curveToRelative(0.37f, -0.37f, 0.88f, -0.58f, 1.4f, -0.59f)
                lineTo(11f, 1f)
                arcTo(2f, 2f, 0f, false, true, 13f, 3f)
                lineToRelative(-0.02f, 2.59f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.39f)
                lineTo(12f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                lineTo(7.73f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.7f, 0.3f)
                lineTo(2.3f, 7.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.41f)
                lineToRelative(2.74f, 2.73f)
                curveToRelative(0.07f, 0.6f, 0.24f, 1.16f, 0.48f, 1.68f)
                arcToRelative(2f, 2f, 0f, false, true, -0.64f, -0.42f)
                lineToRelative(-3.3f, -3.28f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(11f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _TagAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _TagAdd16: ImageVector? = null
