package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StyleGuide20: ImageVector
    get() {
        if (_StyleGuide20 != null) {
            return _StyleGuide20!!
        }
        _StyleGuide20 = ImageVector.Builder(
            name = "StyleGuide20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.62f, 16.26f)
                arcToRelative(1f, 1f, 0f, false, false, 1.23f, 0.7f)
                lineToRelative(5.41f, -1.45f)
                arcToRelative(1f, 1f, 0f, false, false, 0.7f, -1.22f)
                lineTo(13.14f, 3.74f)
                arcToRelative(1f, 1f, 0f, false, false, -1.22f, -0.7f)
                lineTo(6.49f, 4.48f)
                arcToRelative(1f, 1f, 0f, false, false, -0.7f, 1.22f)
                lineToRelative(2.83f, 10.55f)
                close()
                moveToRelative(1.49f, 1.67f)
                arcToRelative(2f, 2f, 0f, false, true, -2.46f, -1.41f)
                lineTo(4.82f, 5.97f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, -2.45f)
                lineToRelative(5.42f, -1.45f)
                arcToRelative(2f, 2f, 0f, false, true, 2.45f, 1.41f)
                lineToRelative(2.83f, 10.55f)
                arcToRelative(2f, 2f, 0f, false, true, -1.4f, 2.45f)
                lineToRelative(-5.42f, 1.45f)
                close()
                moveTo(7f, 18f)
                horizontalLineToRelative(0.14f)
                arcToRelative(2.48f, 2.48f, 0f, false, true, -0.33f, -0.74f)
                lineToRelative(-0.08f, -0.3f)
                arcTo(1f, 1f, 0f, false, true, 6f, 16f)
                verticalLineToRelative(-1.79f)
                lineToRelative(-1f, -3.73f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                close()
                moveTo(4f, 16.5f)
                curveToRelative(0f, 0.15f, 0.01f, 0.3f, 0.04f, 0.45f)
                lineToRelative(-0.06f, -0.02f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, -2.45f)
                lineToRelative(1.42f, -5.33f)
                verticalLineToRelative(3.86f)
                lineToRelative(-0.46f, 1.73f)
                arcTo(1f, 1f, 0f, false, false, 4f, 15.86f)
                verticalLineToRelative(0.64f)
                close()
                moveToRelative(4.25f, -11f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _StyleGuide20!!
    }

@Suppress("ObjectPropertyName")
private var _StyleGuide20: ImageVector? = null
