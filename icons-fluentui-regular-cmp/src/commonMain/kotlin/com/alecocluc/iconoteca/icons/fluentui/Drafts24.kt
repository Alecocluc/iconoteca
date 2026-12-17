package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drafts24: ImageVector
    get() {
        if (_Drafts24 != null) {
            return _Drafts24!!
        }
        _Drafts24 = ImageVector.Builder(
            name = "Drafts24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.88f, 2.83f)
                lineToRelative(0.15f, 0.14f)
                lineToRelative(0.15f, 0.15f)
                arcToRelative(3.58f, 3.58f, 0f, false, true, -0.15f, 4.91f)
                lineTo(9.06f, 20f)
                curveToRelative(-0.27f, 0.28f, -0.62f, 0.48f, -1f, 0.58f)
                lineToRelative(-5.11f, 1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.93f)
                lineToRelative(1.4f, -5.11f)
                curveToRelative(0.1f, -0.38f, 0.3f, -0.72f, 0.57f, -1f)
                lineTo(15.97f, 2.97f)
                arcToRelative(3.58f, 3.58f, 0f, false, true, 4.9f, -0.14f)
                close()
                moveTo(15f, 6.06f)
                lineTo(5.06f, 16f)
                curveToRelative(-0.09f, 0.1f, -0.16f, 0.2f, -0.19f, 0.33f)
                lineToRelative(-1.05f, 3.85f)
                lineToRelative(3.85f, -1.05f)
                curveToRelative(0.13f, -0.03f, 0.24f, -0.1f, 0.33f, -0.2f)
                lineTo(17.94f, 9f)
                lineTo(15f, 6.06f)
                close()
                moveTo(6.53f, 11f)
                lineToRelative(-1.5f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.78f)
                close()
                moveToRelative(4f, -4f)
                lineToRelative(-1.5f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(7.78f)
                close()
                moveToRelative(6.5f, -2.97f)
                lineToRelative(-0.97f, 0.97f)
                lineTo(19f, 7.94f)
                lineToRelative(0.97f, -0.97f)
                arcToRelative(2.08f, 2.08f, 0f, true, false, -2.94f, -2.94f)
                close()
                moveTo(14.53f, 3f)
                lineToRelative(-1.5f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(11.78f)
                close()
            }
        }.build()
        return _Drafts24!!
    }

@Suppress("ObjectPropertyName")
private var _Drafts24: ImageVector? = null
