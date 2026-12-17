package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideSearch28: ImageVector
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
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(17.5f)
                curveTo(24.55f, 4f, 26f, 5.46f, 26f, 7.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.8f, -1.45f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-8.28f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineToRelative(9.78f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.96f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(5.48f)
                curveToRelative(-0.55f, 0.29f, -1.05f, 0.65f, -1.5f, 1.08f)
                verticalLineTo(7.25f)
                close()
                moveToRelative(9.62f, 7.25f)
                arcTo(6.53f, 6.53f, 0f, false, false, 9.97f, 13f)
                horizontalLineToRelative(10.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.63f)
                close()
                moveToRelative(1.38f, 4f)
                horizontalLineToRelative(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.42f)
                curveToRelative(0.11f, 0.48f, 0.17f, 0.98f, 0.17f, 1.5f)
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
