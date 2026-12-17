package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSettings16: ImageVector
    get() {
        if (_DocumentSettings16 != null) {
            return _DocumentSettings16!!
        }
        _DocumentSettings16 = ImageVector.Builder(
            name = "DocumentSettings16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 1f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(8.66f)
                arcTo(5.5f, 5.5f, 0f, false, false, 4f, 5.2f)
                verticalLineTo(2.5f)
                curveTo(4f, 1.67f, 4.67f, 1f, 5.5f, 1f)
                horizontalLineTo(9f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                lineTo(10f, 1.25f)
                close()
                moveTo(1.63f, 9.92f)
                arcToRelative(2f, 2f, 0f, false, false, 1.43f, -2.48f)
                lineToRelative(-0.15f, -0.55f)
                curveToRelative(0.25f, -0.2f, 0.53f, -0.37f, 0.82f, -0.5f)
                lineToRelative(0.34f, 0.36f)
                arcToRelative(2f, 2f, 0f, false, false, 2.9f, 0f)
                lineToRelative(0.33f, -0.35f)
                curveToRelative(0.3f, 0.14f, 0.58f, 0.32f, 0.84f, 0.52f)
                lineTo(8f, 7.34f)
                arcToRelative(2f, 2f, 0f, false, false, 1.46f, 2.52f)
                lineToRelative(0.35f, 0.09f)
                arcToRelative(4.7f, 4.7f, 0f, false, true, 0f, 1.01f)
                lineToRelative(-0.45f, 0.12f)
                arcToRelative(2f, 2f, 0f, false, false, -1.44f, 2.48f)
                lineToRelative(0.16f, 0.55f)
                curveToRelative(-0.25f, 0.2f, -0.53f, 0.37f, -0.82f, 0.5f)
                lineToRelative(-0.34f, -0.36f)
                arcToRelative(2f, 2f, 0f, false, false, -2.9f, 0f)
                lineToRelative(-0.33f, 0.35f)
                curveToRelative(-0.3f, -0.14f, -0.58f, -0.32f, -0.84f, -0.52f)
                lineToRelative(0.13f, -0.42f)
                arcToRelative(2f, 2f, 0f, false, false, -1.46f, -2.52f)
                lineToRelative(-0.35f, -0.09f)
                arcToRelative(4.7f, 4.7f, 0f, false, true, 0f, -1.01f)
                lineToRelative(0.45f, -0.12f)
                close()
                moveToRelative(4.87f, 0.58f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _DocumentSettings16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSettings16: ImageVector? = null
