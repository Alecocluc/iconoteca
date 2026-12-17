package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSquareDown24: ImageVector
    get() {
        if (_ArrowSquareDown24 != null) {
            return _ArrowSquareDown24!!
        }
        _ArrowSquareDown24 = ImageVector.Builder(
            name = "ArrowSquareDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 21f)
                horizontalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18.5f, 3f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(11.03f, 8.72f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.13f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(2.72f, 2.72f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineTo(12f, 7f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(6.69f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                close()
            }
        }.build()
        return _ArrowSquareDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareDown24: ImageVector? = null
