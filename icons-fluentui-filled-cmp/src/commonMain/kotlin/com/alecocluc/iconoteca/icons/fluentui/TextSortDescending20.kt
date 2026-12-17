package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextSortDescending20: ImageVector
    get() {
        if (_TextSortDescending20 != null) {
            return _TextSortDescending20!!
        }
        _TextSortDescending20 = ImageVector.Builder(
            name = "TextSortDescending20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(2.53f)
                lineTo(3.39f, 7.8f)
                arcTo(0.75f, 0.75f, 0f, false, false, 4f, 9f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5.47f)
                lineToRelative(3.14f, -4.3f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(2.7f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineTo(3.03f, 17f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.42f, 0.5f)
                lineToRelative(0.34f, -1f)
                horizontalLineToRelative(2.4f)
                lineToRelative(0.34f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.42f, -0.5f)
                lineTo(6.7f, 10.5f)
                close()
                moveTo(6f, 13.04f)
                lineTo(6.68f, 15f)
                horizontalLineTo(5.32f)
                lineTo(6f, 13.04f)
                close()
                moveTo(14.25f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(12.57f)
                lineToRelative(1.45f, -1.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.1f, 1.02f)
                lineToRelative(-2.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.1f, 0f)
                lineToRelative(-2.75f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.1f, -1.02f)
                lineToRelative(1.45f, 1.58f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextSortDescending20!!
    }

@Suppress("ObjectPropertyName")
private var _TextSortDescending20: ImageVector? = null
