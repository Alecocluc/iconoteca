package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StyleGuide20: ImageVector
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
                moveTo(6.82f, 17.26f)
                curveToRelative(0.07f, 0.27f, 0.19f, 0.52f, 0.33f, 0.74f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-5.54f)
                lineToRelative(1.82f, 6.8f)
                close()
                moveTo(4f, 16.5f)
                curveToRelative(0f, 0.15f, 0.01f, 0.3f, 0.04f, 0.44f)
                lineToRelative(-0.06f, -0.01f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, -2.45f)
                lineToRelative(1.42f, -5.34f)
                lineTo(4f, 16.5f)
                close()
                moveToRelative(3.65f, 0.02f)
                arcToRelative(2f, 2f, 0f, false, false, 2.46f, 1.41f)
                lineToRelative(5.41f, -1.45f)
                arcToRelative(2f, 2f, 0f, false, false, 1.41f, -2.45f)
                lineTo(14.1f, 3.48f)
                arcToRelative(2f, 2f, 0f, false, false, -2.45f, -1.41f)
                lineTo(6.23f, 3.52f)
                arcToRelative(2f, 2f, 0f, false, false, -1.41f, 2.45f)
                lineToRelative(2.83f, 10.55f)
                close()
                moveTo(9f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _StyleGuide20!!
    }

@Suppress("ObjectPropertyName")
private var _StyleGuide20: ImageVector? = null
