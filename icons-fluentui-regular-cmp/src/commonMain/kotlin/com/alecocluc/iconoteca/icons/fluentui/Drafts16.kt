package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drafts16: ImageVector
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
                moveTo(10.27f, 2f)
                arcToRelative(2.62f, 2.62f, 0f, false, true, 3.71f, 3.7f)
                lineToRelative(-7.47f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.56f, 0.35f)
                lineTo(2f, 14.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.96f, -0.96f)
                lineToRelative(1.42f, -3.96f)
                curveToRelative(0.08f, -0.2f, 0.2f, -0.4f, 0.35f, -0.55f)
                lineTo(10.27f, 2f)
                close()
                moveToRelative(3f, 0.7f)
                arcToRelative(1.62f, 1.62f, 0f, false, false, -2.3f, 0f)
                lineToRelative(-0.77f, 0.8f)
                lineToRelative(2.29f, 2.28f)
                lineToRelative(0.78f, -0.78f)
                curveToRelative(0.64f, -0.64f, 0.63f, -1.66f, 0f, -2.3f)
                close()
                moveToRelative(-1.49f, 3.8f)
                lineTo(9.5f, 4.2f)
                lineToRelative(-5.98f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.12f, 0.18f)
                lineToRelative(-1.24f, 3.46f)
                lineToRelative(3.47f, -1.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.18f, -0.12f)
                lineToRelative(5.98f, -6f)
                close()
                moveTo(8.86f, 2f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(6.36f)
                lineToRelative(1f, -1f)
                close()
                moveToRelative(-2f, 2f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4.37f)
                lineToRelative(1f, -1f)
                close()
                moveToRelative(-2f, 2f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(2.37f)
                lineToRelative(1f, -1f)
                close()
            }
        }.build()
        return _Drafts16!!
    }

@Suppress("ObjectPropertyName")
private var _Drafts16: ImageVector? = null
