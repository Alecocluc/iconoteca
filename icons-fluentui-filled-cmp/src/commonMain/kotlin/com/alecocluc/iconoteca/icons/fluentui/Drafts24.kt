package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Drafts24: ImageVector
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
                moveTo(13.94f, 5f)
                lineTo(19f, 10.06f)
                lineTo(9.06f, 20f)
                curveToRelative(-0.27f, 0.28f, -0.62f, 0.48f, -1f, 0.58f)
                lineToRelative(-5.11f, 1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.93f)
                lineToRelative(1.4f, -5.11f)
                curveToRelative(0.1f, -0.38f, 0.3f, -0.72f, 0.57f, -1f)
                lineTo(13.94f, 5f)
                close()
                moveToRelative(-7.41f, 6f)
                lineToRelative(-1.5f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.78f)
                close()
                moveToRelative(14.35f, -8.17f)
                lineToRelative(0.15f, 0.14f)
                lineToRelative(0.15f, 0.15f)
                arcToRelative(3.58f, 3.58f, 0f, false, true, -0.15f, 4.91f)
                lineToRelative(-0.97f, 0.97f)
                lineTo(15f, 3.94f)
                lineToRelative(0.97f, -0.97f)
                arcToRelative(3.58f, 3.58f, 0f, false, true, 4.9f, -0.14f)
                close()
                moveTo(10.53f, 7f)
                lineToRelative(-1.5f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(7.78f)
                close()
                moveToRelative(4f, -4f)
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
