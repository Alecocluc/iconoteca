package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextParagraphDirection24: ImageVector
    get() {
        if (_TextParagraphDirection24 != null) {
            return _TextParagraphDirection24!!
        }
        _TextParagraphDirection24 = ImageVector.Builder(
            name = "TextParagraphDirection24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 3f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                horizontalLineTo(15f)
                verticalLineToRelative(7.2f)
                curveToRelative(0f, 0.45f, 0.34f, 0.8f, 0.75f, 0.8f)
                reflectiveCurveToRelative(0.75f, -0.35f, 0.75f, -0.8f)
                verticalLineTo(4.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(16.7f)
                curveToRelative(0f, 0.45f, 0.34f, 0.8f, 0.75f, 0.8f)
                reflectiveCurveToRelative(0.75f, -0.35f, 0.75f, -0.8f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(0.67f)
                curveToRelative(0.47f, -0.06f, 0.83f, -0.37f, 0.83f, -0.75f)
                curveToRelative(0f, -0.41f, -0.43f, -0.75f, -0.95f, -0.75f)
                horizontalLineTo(13.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(-9.42f, 7.36f)
                arcToRelative(0.67f, 0.67f, 0f, false, true, -0.9f, -0.99f)
                lineTo(4.9f, 9f)
                lineTo(3.18f, 7.13f)
                lineToRelative(-0.06f, -0.08f)
                arcToRelative(0.67f, 0.67f, 0f, false, true, 1.03f, -0.84f)
                lineTo(6.3f, 8.54f)
                lineToRelative(0.06f, 0.08f)
                curveToRelative(0.18f, 0.26f, 0.16f, 0.6f, -0.06f, 0.84f)
                lineToRelative(-2.15f, 2.33f)
                lineToRelative(-0.07f, 0.07f)
                close()
                moveToRelative(1.32f, 8f)
                arcToRelative(0.67f, 0.67f, 0f, false, false, 0.9f, -0.99f)
                lineTo(4.59f, 17f)
                lineToRelative(1.7f, -1.87f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.67f, 0.67f, 0f, false, false, -1.03f, -0.84f)
                lineToRelative(-2.15f, 2.33f)
                lineToRelative(-0.06f, 0.08f)
                curveToRelative(-0.18f, 0.26f, -0.16f, 0.6f, 0.06f, 0.84f)
                lineToRelative(2.15f, 2.33f)
                lineToRelative(0.07f, 0.07f)
                close()
            }
        }.build()
        return _TextParagraphDirection24!!
    }

@Suppress("ObjectPropertyName")
private var _TextParagraphDirection24: ImageVector? = null
