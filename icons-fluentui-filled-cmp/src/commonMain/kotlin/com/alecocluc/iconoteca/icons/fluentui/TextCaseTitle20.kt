package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextCaseTitle20: ImageVector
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
                moveTo(12.5f, 3.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4.66f)
                curveToRelative(0.5f, -0.42f, 1.1f, -0.66f, 1.75f, -0.66f)
                curveToRelative(1.66f, 0f, 3f, 1.57f, 3f, 3.5f)
                reflectiveCurveTo(16.66f, 15f, 15f, 15f)
                curveToRelative(-0.65f, 0f, -1.26f, -0.24f, -1.75f, -0.66f)
                verticalLineToRelative(0.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(15f, 13.5f)
                curveToRelative(0.62f, 0f, 1.5f, -0.67f, 1.5f, -2f)
                reflectiveCurveToRelative(-0.88f, -2f, -1.5f, -2f)
                reflectiveCurveToRelative(-1.5f, 0.67f, -1.5f, 2f)
                reflectiveCurveToRelative(0.88f, 2f, 1.5f, 2f)
                close()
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
            }
        }.build()
        return _TextCaseTitle20!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseTitle20: ImageVector? = null
