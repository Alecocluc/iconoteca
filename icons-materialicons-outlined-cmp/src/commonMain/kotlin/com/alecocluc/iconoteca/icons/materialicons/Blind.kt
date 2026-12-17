package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Blind: ImageVector
    get() {
        if (_Blind != null) {
            return _Blind!!
        }
        _Blind = ImageVector.Builder(
            name = "Blind",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 3.5f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.13f, 7.12f)
                curveToRelative(-0.17f, -0.35f, -0.44f, -0.65f, -0.8f, -0.85f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, -1.93f, -0.03f)
                verticalLineToRelative(-0.01f)
                lineTo(4f, 9.3f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3.54f)
                lineToRelative(1.5f, -0.85f)
                curveTo(7.18f, 10.71f, 7f, 11.85f, 7f, 13f)
                verticalLineToRelative(5.33f)
                lineTo(4.4f, 21.8f)
                lineTo(6f, 23f)
                lineToRelative(3f, -4f)
                lineToRelative(0.22f, -3.54f)
                lineTo(11f, 18f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6.5f)
                lineToRelative(-1.97f, -2.81f)
                curveToRelative(-0.04f, -0.52f, -0.14f, -1.76f, 0.45f, -3.4f)
                curveToRelative(0.75f, 1.14f, 1.88f, 1.98f, 3.2f, 2.41f)
                lineTo(20.63f, 23f)
                lineToRelative(0.87f, -0.5f)
                lineToRelative(-5.48f, -9.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2f)
                curveToRelative(-0.49f, 0f, -2.88f, 0.17f, -4.08f, -2.21f)
            }
        }.build()
        return _Blind!!
    }

@Suppress("ObjectPropertyName")
private var _Blind: ImageVector? = null
