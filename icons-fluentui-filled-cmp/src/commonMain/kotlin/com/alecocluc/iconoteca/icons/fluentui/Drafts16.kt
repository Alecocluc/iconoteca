package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Drafts16: ImageVector
    get() {
        if (_Drafts16 != null) {
            return _Drafts16!!
        }
        _Drafts16 = ImageVector.Builder(
            name = "Drafts16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.98f, 2f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.71f, 0f)
                lineToRelative(-0.78f, 0.78f)
                lineToRelative(3.7f, 3.71f)
                lineToRelative(0.8f, -0.79f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -0.01f, -3.7f)
                close()
                moveTo(2.8f, 9.49f)
                lineToRelative(5.98f, -6f)
                lineToRelative(3.71f, 3.7f)
                lineToRelative(-5.98f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.56f, 0.36f)
                lineTo(2f, 14.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.96f, -0.96f)
                lineToRelative(1.42f, -3.96f)
                curveToRelative(0.08f, -0.2f, 0.2f, -0.4f, 0.35f, -0.55f)
                close()
                moveTo(1.5f, 2f)
                horizontalLineToRelative(7.36f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(5.36f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(3.37f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _Drafts16!!
    }

@Suppress("ObjectPropertyName")
private var _Drafts16: ImageVector? = null
