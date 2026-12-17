package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentSearch20: ImageVector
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
                moveTo(4f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.59f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(3.91f, 3.91f)
                curveToRelative(0.28f, 0.28f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.35f, -0.56f)
                lineToRelative(-0.44f, -0.44f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5.03f)
                curveToRelative(-0.35f, 0.04f, -0.68f, 0.11f, -1f, 0.23f)
                verticalLineTo(4f)
                close()
                moveToRelative(7.5f, 3f)
                horizontalLineToRelative(3.3f)
                lineTo(11f, 3.2f)
                verticalLineToRelative(3.3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(-6f, 10f)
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
