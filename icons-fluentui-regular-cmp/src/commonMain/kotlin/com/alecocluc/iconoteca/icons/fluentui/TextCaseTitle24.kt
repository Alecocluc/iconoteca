package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextCaseTitle24: ImageVector
    get() {
        if (_TextCaseTitle24 != null) {
            return _TextCaseTitle24!!
        }
        _TextCaseTitle24 = ImageVector.Builder(
            name = "TextCaseTitle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(15.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.24f)
                curveToRelative(0.68f, 0.62f, 1.55f, 0.99f, 2.5f, 0.99f)
                curveToRelative(2.2f, 0f, 4f, -2.01f, 4f, -4.5f)
                reflectiveCurveTo(21.2f, 11f, 19f, 11f)
                curveToRelative(-0.95f, 0f, -1.82f, 0.37f, -2.5f, 0.99f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 12.5f)
                curveToRelative(0f, -1.83f, 1.28f, -3f, 2.5f, -3f)
                reflectiveCurveToRelative(2.5f, 1.17f, 2.5f, 3f)
                reflectiveCurveToRelative(-1.28f, 3f, -2.5f, 3f)
                reflectiveCurveToRelative(-2.5f, -1.17f, -2.5f, -3f)
                close()
                moveTo(7.76f, 3f)
                curveToRelative(0.31f, 0f, 0.6f, 0.2f, 0.7f, 0.5f)
                lineToRelative(5.5f, 15.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.42f, 0.5f)
                lineToRelative(-1.42f, -4f)
                horizontalLineTo(4.01f)
                lineToRelative(-1.56f, 4.02f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.4f, -0.54f)
                lineToRelative(6f, -15.5f)
                curveToRelative(0.11f, -0.3f, 0.4f, -0.48f, 0.71f, -0.48f)
                close()
                moveToRelative(-0.04f, 2.9f)
                lineTo(4.59f, 14f)
                horizontalLineToRelative(6f)
                lineTo(7.72f, 5.9f)
                close()
            }
        }.build()
        return _TextCaseTitle24!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseTitle24: ImageVector? = null
