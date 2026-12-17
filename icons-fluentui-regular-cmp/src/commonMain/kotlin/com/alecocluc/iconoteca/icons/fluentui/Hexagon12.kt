package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Hexagon12: ImageVector
    get() {
        if (_Hexagon12 != null) {
            return _Hexagon12!!
        }
        _Hexagon12 = ImageVector.Builder(
            name = "Hexagon12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.33f, 2.63f)
                curveToRelative(0.23f, -0.4f, 0.64f, -0.63f, 1.08f, -0.63f)
                horizontalLineToRelative(3.17f)
                curveToRelative(0.45f, 0f, 0.86f, 0.24f, 1.09f, 0.63f)
                lineToRelative(1.58f, 2.75f)
                curveToRelative(0.23f, 0.38f, 0.23f, 0.86f, 0f, 1.24f)
                lineTo(8.67f, 9.37f)
                curveToRelative(-0.23f, 0.4f, -0.64f, 0.63f, -1.09f, 0.63f)
                horizontalLineTo(4.41f)
                curveToRelative(-0.44f, 0f, -0.85f, -0.24f, -1.08f, -0.63f)
                lineTo(1.75f, 6.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.24f)
                lineToRelative(1.58f, -2.75f)
                close()
                moveTo(4.41f, 3f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.21f, 0.13f)
                lineTo(2.6f, 5.88f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0f, 0.24f)
                lineTo(4.2f, 8.87f)
                curveToRelative(0.04f, 0.08f, 0.13f, 0.13f, 0.21f, 0.13f)
                horizontalLineToRelative(3.17f)
                curveToRelative(0.1f, 0f, 0.18f, -0.05f, 0.22f, -0.13f)
                lineTo(9.4f, 6.12f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0f, -0.24f)
                lineTo(7.8f, 3.13f)
                arcTo(0.25f, 0.25f, 0f, false, false, 7.58f, 3f)
                horizontalLineTo(4.41f)
                close()
            }
        }.build()
        return _Hexagon12!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon12: ImageVector? = null
