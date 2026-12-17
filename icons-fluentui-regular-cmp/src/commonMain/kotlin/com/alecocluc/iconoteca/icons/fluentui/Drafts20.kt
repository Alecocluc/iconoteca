package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drafts20: ImageVector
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
                moveToRelative(13.25f, 2.82f)
                lineToRelative(-9.61f, 9.6f)
                lineToRelative(-0.12f, 0.13f)
                arcToRelative(2f, 2f, 0f, false, false, -0.4f, 0.76f)
                lineToRelative(-1.1f, 4.06f)
                lineToRelative(-0.02f, 0.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.53f)
                lineToRelative(4.06f, -1.1f)
                lineToRelative(0.16f, -0.06f)
                arcToRelative(2f, 2f, 0f, false, false, 0.73f, -0.46f)
                lineToRelative(9.6f, -9.6f)
                lineToRelative(0.13f, -0.15f)
                arcToRelative(2.78f, 2.78f, 0f, false, false, -4.06f, -3.8f)
                close()
                moveToRelative(-8.9f, 10.31f)
                lineToRelative(8.04f, -8.04f)
                lineToRelative(2.52f, 2.52f)
                lineToRelative(-8.04f, 8.04f)
                lineToRelative(-0.1f, 0.09f)
                lineToRelative(-0.1f, 0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -0.25f, 0.1f)
                lineToRelative(-3.2f, 0.87f)
                lineToRelative(0.87f, -3.2f)
                lineToRelative(0.04f, -0.13f)
                arcToRelative(1f, 1f, 0f, false, true, 0.22f, -0.32f)
                close()
                moveToRelative(12.12f, -9.6f)
                lineToRelative(0.11f, 0.11f)
                curveToRelative(0.59f, 0.7f, 0.55f, 1.75f, -0.1f, 2.4f)
                lineToRelative(-0.87f, 0.87f)
                lineToRelative(-2.52f, -2.53f)
                lineToRelative(0.86f, -0.86f)
                lineToRelative(0.12f, -0.1f)
                curveToRelative(0.7f, -0.59f, 1.75f, -0.55f, 2.4f, 0.1f)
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
                moveToRelative(-4f, 4f)
                lineToRelative(1f, -1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.15f)
                close()
            }
        }.build()
        return _Drafts20!!
    }

@Suppress("ObjectPropertyName")
private var _Drafts20: ImageVector? = null
