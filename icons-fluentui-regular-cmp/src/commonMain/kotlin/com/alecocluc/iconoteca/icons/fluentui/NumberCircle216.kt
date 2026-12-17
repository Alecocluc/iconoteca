package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle216: ImageVector
    get() {
        if (_NumberCircle216 != null) {
            return _NumberCircle216!!
        }
        _NumberCircle216 = ImageVector.Builder(
            name = "NumberCircle216",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(6f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveTo(6.9f, 6.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.6f)
                curveToRelative(0.04f, -0.05f, 0.07f, -0.1f, 0.14f, -0.16f)
                curveToRelative(0.09f, -0.09f, 0.2f, -0.2f, 0.36f, -0.32f)
                curveToRelative(0.32f, -0.23f, 0.8f, -0.47f, 1.4f, -0.47f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                curveToRelative(0f, 0.55f, -0.27f, 1f, -0.59f, 1.37f)
                curveToRelative(-0.3f, 0.36f, -0.71f, 0.7f, -1.07f, 1f)
                lineToRelative(-0.02f, 0.02f)
                arcTo(8.36f, 8.36f, 0f, false, false, 7.18f, 10f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                curveToRelative(0f, -0.55f, 0.28f, -1f, 0.59f, -1.37f)
                curveToRelative(0.3f, -0.36f, 0.7f, -0.7f, 1.07f, -1f)
                lineToRelative(0.02f, -0.01f)
                curveToRelative(0.38f, -0.32f, 0.72f, -0.6f, 0.97f, -0.9f)
                curveToRelative(0.25f, -0.29f, 0.35f, -0.52f, 0.35f, -0.72f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                curveToRelative(-0.33f, 0f, -0.6f, 0.13f, -0.8f, 0.28f)
                curveToRelative(-0.1f, 0.07f, -0.18f, 0.15f, -0.24f, 0.2f)
                lineToRelative(-0.06f, 0.07f)
                close()
            }
        }.build()
        return _NumberCircle216!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle216: ImageVector? = null
