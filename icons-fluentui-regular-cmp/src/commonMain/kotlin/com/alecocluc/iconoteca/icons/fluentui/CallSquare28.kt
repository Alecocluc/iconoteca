package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CallSquare28: ImageVector
    get() {
        if (_CallSquare28 != null) {
            return _CallSquare28!!
        }
        _CallSquare28 = ImageVector.Builder(
            name = "CallSquare28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(6.75f)
                close()
                moveTo(4.5f, 6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(3.97f, 4.4f)
                curveTo(9.91f, 10.43f, 11.87f, 10f, 14f, 10f)
                curveToRelative(2.13f, 0f, 4.09f, 0.43f, 5.53f, 1.15f)
                curveToRelative(1.4f, 0.7f, 2.47f, 1.77f, 2.47f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.04f)
                lineToRelative(-0.14f, 1.85f)
                arcToRelative(2f, 2f, 0f, false, true, -2.23f, 1.84f)
                lineTo(18f, 17.8f)
                arcToRelative(2f, 2f, 0f, false, true, -1.72f, -1.56f)
                lineToRelative(-0.43f, -1.98f)
                curveToRelative(-0.03f, -0.13f, -0.1f, -0.2f, -0.15f, -0.21f)
                arcToRelative(4.6f, 4.6f, 0f, false, false, -1.7f, -0.29f)
                curveToRelative(-0.83f, 0f, -1.4f, 0.17f, -1.7f, 0.29f)
                curveToRelative(-0.05f, 0.02f, -0.12f, 0.08f, -0.15f, 0.21f)
                lineToRelative(-0.43f, 1.98f)
                arcTo(2f, 2f, 0f, false, true, 10f, 17.8f)
                lineToRelative(-1.63f, 0.2f)
                arcToRelative(2f, 2f, 0f, false, true, -2.23f, -1.85f)
                lineTo(6f, 14.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.04f)
                curveToRelative(0f, -1.33f, 1.06f, -2.4f, 2.47f, -3.1f)
                close()
            }
        }.build()
        return _CallSquare28!!
    }

@Suppress("ObjectPropertyName")
private var _CallSquare28: ImageVector? = null
