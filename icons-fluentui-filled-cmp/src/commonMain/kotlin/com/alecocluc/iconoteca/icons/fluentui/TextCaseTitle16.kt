package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextCaseTitle16: ImageVector
    get() {
        if (_TextCaseTitle16 != null) {
            return _TextCaseTitle16!!
        }
        _TextCaseTitle16 = ImageVector.Builder(
            name = "TextCaseTitle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.7f, 2.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3.5f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, 0.52f)
                lineToRelative(0.93f, -2.51f)
                horizontalLineToRelative(3.74f)
                lineToRelative(0.93f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, -0.5f)
                lineToRelative(-3.5f, -9.5f)
                close()
                moveToRelative(0.62f, 6.01f)
                horizontalLineTo(3.68f)
                lineTo(5f, 5.17f)
                lineToRelative(1.32f, 3.58f)
                close()
                moveToRelative(4.18f, -6.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4.3f)
                curveToRelative(0.34f, -0.2f, 0.7f, -0.3f, 1.1f, -0.3f)
                curveToRelative(1.44f, 0f, 2.6f, 1.4f, 2.6f, 3.13f)
                curveToRelative(0f, 1.72f, -1.16f, 3.12f, -2.6f, 3.12f)
                curveToRelative(-0.43f, 0f, -0.85f, -0.13f, -1.21f, -0.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.39f, -0.39f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 7.88f)
                curveToRelative(0f, 1.16f, 0.74f, 1.62f, 1.1f, 1.62f)
                curveToRelative(0.37f, 0f, 1.1f, -0.46f, 1.1f, -1.63f)
                curveToRelative(0f, -1.16f, -0.73f, -1.62f, -1.1f, -1.62f)
                curveToRelative(-0.36f, 0f, -1.1f, 0.46f, -1.1f, 1.63f)
                close()
            }
        }.build()
        return _TextCaseTitle16!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseTitle16: ImageVector? = null
