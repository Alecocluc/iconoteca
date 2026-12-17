package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowParagraph20: ImageVector
    get() {
        if (_ArrowParagraph20 != null) {
            return _ArrowParagraph20!!
        }
        _ArrowParagraph20 = ImageVector.Builder(
            name = "ArrowParagraph20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.15f, 10.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(10.71f, 8f)
                horizontalLineToRelative(4.79f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18f, 5.5f)
                verticalLineToRelative(-3f)
                reflectiveCurveToRelative(0f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.5f, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4.8f)
                lineToRelative(2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(3f, 3f)
                close()
                moveToRelative(-4.3f, -1.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(9.29f, 12f)
                horizontalLineTo(2.5f)
                reflectiveCurveToRelative(-0.5f, 0f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.5f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(6.8f)
                lineToRelative(-2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-3f, -3f)
                close()
            }
        }.build()
        return _ArrowParagraph20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowParagraph20: ImageVector? = null
