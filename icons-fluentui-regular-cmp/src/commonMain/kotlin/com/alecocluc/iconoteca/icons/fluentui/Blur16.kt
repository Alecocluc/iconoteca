package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Blur16: ImageVector
    get() {
        if (_Blur16 != null) {
            return _Blur16!!
        }
        _Blur16 = ImageVector.Builder(
            name = "Blur16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, false, 4.47f, 10f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                arcTo(5f, 5f, 0f, false, true, 8f, 3f)
                horizontalLineToRelative(3.32f)
                curveToRelative(-0.95f, -0.63f, -2.1f, -1f, -3.32f, -1f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(4.47f)
                curveToRelative(0.28f, 0.3f, 0.52f, 0.64f, 0.73f, 1f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                close()
                moveToRelative(5.66f, 2f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(5.92f)
                arcToRelative(5.95f, 5.95f, 0f, false, false, -0.26f, -1f)
                close()
                moveTo(8f, 8f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, 0.34f, -0.03f, 0.67f, -0.08f, 1f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                close()
                moveToRelative(5.66f, 2f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(5.2f)
                curveToRelative(0.18f, -0.32f, 0.34f, -0.65f, 0.46f, -1f)
                close()
            }
        }.build()
        return _Blur16!!
    }

@Suppress("ObjectPropertyName")
private var _Blur16: ImageVector? = null
