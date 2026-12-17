package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextCaseUppercase20: ImageVector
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
                moveTo(6.5f, 3.25f)
                curveToRelative(0.31f, 0f, 0.59f, 0.2f, 0.7f, 0.5f)
                lineToRelative(3.64f, 10.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.41f, 0.5f)
                lineToRelative(-0.78f, -2.25f)
                horizontalLineTo(4.06f)
                lineToRelative(-0.86f, 2.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.54f)
                lineToRelative(3.98f, -10.5f)
                curveToRelative(0.12f, -0.3f, 0.4f, -0.48f, 0.71f, -0.48f)
                close()
                moveTo(4.62f, 11f)
                horizontalLineToRelative(3.5f)
                lineTo(6.45f, 6.2f)
                lineTo(4.63f, 11f)
                close()
                moveTo(12f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(14.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.75f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 1.71f, -6.55f)
                arcToRelative(3.12f, 3.12f, 0f, false, false, -2.34f, -5.2f)
                horizontalLineTo(12f)
                close()
                moveToRelative(3.75f, 3.13f)
                curveToRelative(0f, 0.9f, -0.73f, 1.62f, -1.63f, 1.62f)
                horizontalLineToRelative(-1.37f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.38f)
                curveToRelative(0.9f, 0f, 1.62f, 0.73f, 1.62f, 1.63f)
                close()
                moveToRelative(-1f, 7.12f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                close()
            }
        }.build()
        return _TextCaseUppercase20!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseUppercase20: ImageVector? = null
