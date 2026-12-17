package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSearch20: ImageVector
    get() {
        if (_DocumentSearch20 != null) {
            return _DocumentSearch20!!
        }
        _DocumentSearch20 = ImageVector.Builder(
            name = "DocumentSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                verticalLineTo(2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(5.76f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 5.56f, 6.18f)
                lineToRelative(2f, 2f)
                curveToRelative(0.16f, 0.16f, 0.28f, 0.36f, 0.35f, 0.56f)
                horizontalLineToRelative(2.59f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(2.25f)
                lineTo(15.75f, 7f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(5.5f, 17f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(8.3f, 15.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 5.5f, 17f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _DocumentSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSearch20: ImageVector? = null
