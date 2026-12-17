package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Drafts20: ImageVector
    get() {
        if (_Drafts20 != null) {
            return _Drafts20!!
        }
        _Drafts20 = ImageVector.Builder(
            name = "Drafts20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.61f, 8.32f)
                lineToRelative(-3.93f, -3.94f)
                lineToRelative(-8.04f, 8.04f)
                lineToRelative(-0.12f, 0.13f)
                arcToRelative(2f, 2f, 0f, false, false, -0.4f, 0.76f)
                lineToRelative(-1.1f, 4.06f)
                lineToRelative(-0.02f, 0.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.53f)
                lineToRelative(4.06f, -1.1f)
                lineToRelative(0.16f, -0.06f)
                arcToRelative(2f, 2f, 0f, false, false, 0.73f, -0.46f)
                lineToRelative(8.03f, -8.04f)
                close()
                moveToRelative(1.57f, -5.5f)
                arcToRelative(2.78f, 2.78f, 0f, false, false, -3.93f, 0f)
                lineToRelative(-0.87f, 0.86f)
                lineToRelative(3.94f, 3.93f)
                lineToRelative(0.86f, -0.86f)
                lineToRelative(0.13f, -0.14f)
                curveToRelative(0.96f, -1.09f, 0.91f, -2.75f, -0.13f, -3.8f)
                close()
                moveTo(11.65f, 3f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(8.15f)
                lineToRelative(1f, -1f)
                close()
                moveToRelative(-3f, 3f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.15f)
                lineToRelative(1f, -1f)
                close()
                moveToRelative(-3f, 3f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(3.15f)
                close()
            }
        }.build()
        return _Drafts20!!
    }

@Suppress("ObjectPropertyName")
private var _Drafts20: ImageVector? = null
