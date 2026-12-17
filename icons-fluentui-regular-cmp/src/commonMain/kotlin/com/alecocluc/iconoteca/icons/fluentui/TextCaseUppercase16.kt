package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextCaseUppercase16: ImageVector
    get() {
        if (_TextCaseUppercase16 != null) {
            return _TextCaseUppercase16!!
        }
        _TextCaseUppercase16 = ImageVector.Builder(
            name = "TextCaseUppercase16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2.5f)
                curveToRelative(0.21f, 0f, 0.4f, 0.13f, 0.47f, 0.33f)
                lineToRelative(3.5f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.34f)
                lineTo(6.55f, 10f)
                horizontalLineToRelative(-4.1f)
                lineToRelative(-0.98f, 2.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.34f)
                lineToRelative(3.5f, -9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.33f)
                close()
                moveToRelative(0f, 1.95f)
                lineTo(2.82f, 9f)
                horizontalLineToRelative(3.36f)
                lineTo(4.5f, 4.45f)
                close()
                moveToRelative(5f, -1.95f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 3f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, false, 1.16f, -5.77f)
                arcToRelative(2.74f, 2.74f, 0f, false, false, -1.91f, -4.73f)
                horizontalLineTo(9.5f)
                close()
                moveTo(13f, 5.25f)
                curveTo(13f, 6.22f, 12.22f, 7f, 11.25f, 7f)
                horizontalLineTo(10f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                close()
                moveTo(12f, 12f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                close()
            }
        }.build()
        return _TextCaseUppercase16!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseUppercase16: ImageVector? = null
