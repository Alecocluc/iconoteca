package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextCaseTitle16: ImageVector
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
                moveTo(5f, 2.5f)
                curveToRelative(0.21f, 0f, 0.4f, 0.13f, 0.47f, 0.33f)
                lineToRelative(3.5f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.34f)
                lineTo(7.05f, 10f)
                horizontalLineToRelative(-4.1f)
                lineToRelative(-0.98f, 2.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.34f)
                lineToRelative(3.5f, -9.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 2.5f)
                close()
                moveToRelative(0f, 1.95f)
                lineTo(3.32f, 9f)
                horizontalLineToRelative(3.36f)
                lineTo(5f, 4.45f)
                close()
                moveToRelative(5.5f, -1.95f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4.6f)
                curveToRelative(0.42f, -0.38f, 0.94f, -0.6f, 1.5f, -0.6f)
                curveToRelative(1.38f, 0f, 2.5f, 1.34f, 2.5f, 3f)
                reflectiveCurveToRelative(-1.12f, 3f, -2.5f, 3f)
                curveToRelative(-0.56f, 0f, -1.08f, -0.22f, -1.5f, -0.6f)
                verticalLineToRelative(0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(2f, 9.5f)
                curveToRelative(0.67f, 0f, 1.5f, -0.72f, 1.5f, -2f)
                reflectiveCurveToRelative(-0.83f, -2f, -1.5f, -2f)
                reflectiveCurveToRelative(-1.5f, 0.72f, -1.5f, 2f)
                reflectiveCurveToRelative(0.83f, 2f, 1.5f, 2f)
                close()
            }
        }.build()
        return _TextCaseTitle16!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseTitle16: ImageVector? = null
