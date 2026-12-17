package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowParagraph20: ImageVector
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
                moveTo(17.25f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.25f, 8f)
                horizontalLineToRelative(-3.8f)
                lineToRelative(1.36f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.12f, 1f)
                lineTo(9.2f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1f)
                lineTo(11.7f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.12f, 1f)
                lineToRelative(-1.36f, 1.5f)
                horizontalLineToRelative(3.8f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(8.3f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.1f, 1f)
                lineTo(8.55f, 12f)
                horizontalLineToRelative(-5.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.8f)
                lineTo(7.2f, 15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.1f, 1f)
                lineToRelative(2.5f, -2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1f)
                lineTo(8.3f, 9.5f)
                close()
            }
        }.build()
        return _ArrowParagraph20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowParagraph20: ImageVector? = null
