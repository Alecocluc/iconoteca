package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideSearch28: ImageVector
    get() {
        if (_SlideSearch28 != null) {
            return _SlideSearch28!!
        }
        _SlideSearch28 = ImageVector.Builder(
            name = "SlideSearch28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(6.56f)
                arcTo(6.48f, 6.48f, 0f, false, true, 9.97f, 13f)
                horizontalLineToRelative(10.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.63f)
                curveToRelative(0.57f, 0.73f, 0.99f, 1.57f, 1.2f, 2.5f)
                horizontalLineToRelative(5.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(13f)
                curveToRelative(0f, 1.16f, -0.3f, 2.25f, -0.84f, 3.19f)
                lineTo(14.47f, 24f)
                horizontalLineToRelative(8.28f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.25f)
                verticalLineTo(7.25f)
                curveTo(26f, 5.45f, 24.55f, 4f, 22.75f, 4f)
                horizontalLineTo(5.25f)
                close()
                moveTo(7f, 9.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 9.75f)
                close()
                moveToRelative(3.88f, 12.07f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.9f, 2.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.9f, -2.9f)
                close()
                moveToRelative(-0.38f, -3.32f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _SlideSearch28!!
    }

@Suppress("ObjectPropertyName")
private var _SlideSearch28: ImageVector? = null
