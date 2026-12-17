package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextCaseUppercase20: ImageVector
    get() {
        if (_TextCaseUppercase20 != null) {
            return _TextCaseUppercase20!!
        }
        _TextCaseUppercase20 = ImageVector.Builder(
            name = "TextCaseUppercase20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.96f, 3.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, -0.02f)
                lineTo(3.29f, 11f)
                horizontalLineToRelative(-0.02f)
                verticalLineToRelative(0.05f)
                lineToRelative(-1.24f, 3.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, 0.36f)
                lineTo(3.98f, 12f)
                horizontalLineToRelative(4.76f)
                lineToRelative(0.92f, 2.66f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.95f, -0.32f)
                lineTo(6.96f, 3.84f)
                close()
                moveTo(4.36f, 11f)
                lineToRelative(2.1f, -5.54f)
                lineTo(8.4f, 11f)
                horizontalLineTo(4.36f)
                close()
                moveToRelative(7.14f, -7.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(14.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 1.3f, -6.23f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, -1.93f, -5.02f)
                horizontalLineTo(11.5f)
                close()
                moveToRelative(4f, 2.88f)
                curveToRelative(0f, 1.03f, -0.84f, 1.87f, -1.88f, 1.87f)
                horizontalLineTo(12f)
                verticalLineTo(4.75f)
                horizontalLineToRelative(1.63f)
                curveToRelative(1.03f, 0f, 1.87f, 0.84f, 1.87f, 1.88f)
                close()
                moveTo(14.25f, 14f)
                horizontalLineTo(12f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(2.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 4.5f)
                close()
            }
        }.build()
        return _TextCaseUppercase20!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseUppercase20: ImageVector? = null
