package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextCaseTitle20: ImageVector
    get() {
        if (_TextCaseTitle20 != null) {
            return _TextCaseTitle20!!
        }
        _TextCaseTitle20 = ImageVector.Builder(
            name = "TextCaseTitle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4.9f)
                curveToRelative(0.53f, -0.56f, 1.23f, -0.9f, 2f, -0.9f)
                curveToRelative(1.66f, 0f, 3f, 1.57f, 3f, 3.5f)
                reflectiveCurveTo(16.66f, 15f, 15f, 15f)
                curveToRelative(-0.77f, 0f, -1.47f, -0.34f, -2f, -0.9f)
                verticalLineToRelative(0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(15f, 14f)
                curveToRelative(0.97f, 0f, 2f, -0.97f, 2f, -2.5f)
                reflectiveCurveTo(15.97f, 9f, 15f, 9f)
                reflectiveCurveToRelative(-2f, 0.97f, -2f, 2.5f)
                reflectiveCurveToRelative(1.03f, 2.5f, 2f, 2.5f)
                close()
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
            }
        }.build()
        return _TextCaseTitle20!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseTitle20: ImageVector? = null
