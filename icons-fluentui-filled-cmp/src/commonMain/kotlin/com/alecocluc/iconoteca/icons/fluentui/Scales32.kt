package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Scales32: ImageVector
    get() {
        if (_Scales32 != null) {
            return _Scales32!!
        }
        _Scales32 = ImageVector.Builder(
            name = "Scales32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(1.56f)
                lineToRelative(-3.5f, 9.14f)
                arcToRelative(1f, 1f, 0f, false, false, -0.06f, 0.36f)
                curveTo(3f, 18.08f, 4.92f, 20f, 7.5f, 20f)
                reflectiveCurveToRelative(4.5f, -1.92f, 4.5f, -4.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.07f, -0.36f)
                lineTo(8.44f, 6f)
                horizontalLineTo(15f)
                verticalLineToRelative(16f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                horizontalLineToRelative(-6f)
                verticalLineTo(6f)
                horizontalLineToRelative(6.43f)
                lineToRelative(-3.37f, 9.15f)
                arcToRelative(1f, 1f, 0f, false, false, -0.06f, 0.35f)
                curveToRelative(0f, 2.58f, 1.92f, 4.5f, 4.5f, 4.5f)
                reflectiveCurveToRelative(4.5f, -1.92f, 4.5f, -4.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.06f, -0.35f)
                lineTo(25.57f, 6f)
                horizontalLineTo(27f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(2.5f, 5.14f)
                lineToRelative(2.05f, 5.36f)
                horizontalLineToRelative(-4.1f)
                lineTo(7.5f, 9.14f)
                close()
                moveToRelative(14.93f, 5.36f)
                lineToRelative(2.07f, -5.6f)
                lineToRelative(2.07f, 5.6f)
                horizontalLineToRelative(-4.14f)
                close()
            }
        }.build()
        return _Scales32!!
    }

@Suppress("ObjectPropertyName")
private var _Scales32: ImageVector? = null
